package main.java.elevator;

import common.Main_system;

import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

/**
 * σημείο εκκίνησης του ανελκυστήρα.
 *
 * Χρήση:
 *   java -jar elevator-controller-1.0.jar <γράμμα> [όροφοι] [ανελκυστήρες] [ταχύτητα] [θύρες_sec] [port]
 *
 * Παραδείγματα:
 *   java -jar elevator-controller-1.0.jar A                 (20 όροφοι, 4 ανελκυστήρες, port 8081)
 *   java -jar elevator-controller-1.0.jar B 50 4 2 3 9000
 *
 * ταχύτητα = όροφοι ανά δευτερόλεπτο, θύρες_sec = πόσα δευτερόλεπτα μένουν ανοιχτές οι πόρτες.
 * Προεπιλεγμένο port = 8080 + θέση του γράμματος (A=8081, B=8082, ...). Το κεντρικό σύστημα
 * πρέπει να χρησιμοποιεί την ίδια αντιστοιχία.
 */
public class ElevatorMain {

    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        System.setErr(new PrintStream(System.err, true, StandardCharsets.UTF_8));

        if (args.length < 1 || !args[0].toUpperCase().matches("[A-T]")) {
            usage("Δώσε το γράμμα του ανελκυστήρα (A έως T).");
            return;
        }
        String id = args[0].toUpperCase();
        int index = id.charAt(0) - 'A';

        Main_system config = new Main_system();
        int port;
        try {
            config.setAll_floors(args.length > 1 ? Integer.parseInt(args[1]) : 20);
            config.setAll_elevators(args.length > 2 ? Integer.parseInt(args[2]) : 4);
            config.setSpeed(args.length > 3 ? Integer.parseInt(args[3]) : 1);
            config.setDoor_duration(args.length > 4 ? Integer.parseInt(args[4]) : 2);
            port = args.length > 5 ? Integer.parseInt(args[5]) : 8081 + index;
        } catch (NumberFormatException e) {
            usage("Όλες οι παράμετροι εκτός από το γράμμα πρέπει να είναι ακέραιοι αριθμοί.");
            return;
        } catch (IllegalArgumentException e) {
            usage(e.getMessage());
            return;
        }
        if (index >= config.getAll_elevators()) {
            usage("Το γράμμα " + id + " δεν αντιστοιχεί σε ανελκυστήρα (υπάρχουν "
                    + config.getAll_elevators() + ").");
            return;
        }

        ElevatorUnit elevator = new ElevatorController(id, config); // κλάση του Ατόμου 5
        ElevatorApiServer server = new ElevatorApiServer(elevator, id, port);
        ElevatorDisplay display = new ElevatorDisplay(elevator::getStatus);

        elevator.start();
        try {
            server.start();
        } catch (IOException e) {
            System.err.println("Αδυναμία εκκίνησης server στο port " + port + ": " + e.getMessage());
            elevator.stop();
            return;
        }
        display.start();

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            display.stop();
            server.stop();
            elevator.stop();
        }));

        System.out.printf("Ο ανελκυστήρας %s ξεκίνησε στο http://localhost:%d (όροφοι 0-%d)%n",
                id, port, config.getAll_floors() - 1);

        try {
            Thread.currentThread().join(); // τρέχει μέχρι Ctrl+C
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private static void usage(String message) {
        System.err.println(message);
        System.err.println("Χρήση: java -jar elevator-controller-1.0.jar <γράμμα> "
                + "[όροφοι] [ανελκυστήρες] [ταχύτητα] [θύρες_sec] [port]");
    }
}
