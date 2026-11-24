package elevator;

import common.Direction_state;
import common.Movement_state;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.function.Supplier;

/**
 * ΑΤΟΜΟ 4 - βήμα 19: οθόνη ανελκυστήρα στη γραμμή εντολών.
 * Εμφανίζει όροφο, κατεύθυνση, πόρτες και επόμενες στάσεις. Τυπώνει μόνο όταν αλλάζει κάτι.
 */
public class ElevatorDisplay {

    private final Supplier<Movement_state> statusSource;
    private final ScheduledExecutorService scheduler;
    private String last = "";

    public ElevatorDisplay(Supplier<Movement_state> statusSource) {
        this.statusSource = statusSource;
        this.scheduler = Executors.newSingleThreadScheduledExecutor(r -> {
            Thread t = new Thread(r, "elevator-display");
            t.setDaemon(true);
            return t;
        });
    }

    public void start() {
        scheduler.scheduleAtFixedRate(this::refresh, 0, 200, TimeUnit.MILLISECONDS);
    }

    public void stop() {
        scheduler.shutdownNow();
    }

    private void refresh() {
        String line = format(statusSource.get());
        if (!line.equals(last)) {
            last = line;
            System.out.println(line);
        }
    }

    static String format(Movement_state s) {
        return String.format("[Ανελκυστήρας %s] όροφος %d | %s | πόρτες %s | επόμενες στάσεις: %s",
                s.getElevator_name(), s.getCurrent_floor(), arrow(s.getDirection_state()),
                s.openDoors() ? "ΑΝΟΙΧΤΕΣ" : "κλειστές", s.getStopsToEnd());
    }

    private static String arrow(Direction_state d) {
        if (d == null) {
            return "-";
        }
        return switch (d) {
            case UP -> "▲ πάνω";
            case DOWN -> "▼ κάτω";
            case IMMOBILE -> "• ακίνητος";
            case DANGER_STATE -> "! ΚΙΝΔΥΝΟΣ";
        };
    }
}
