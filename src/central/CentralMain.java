package central;

public class CentralMain {
        public static void main(String[] args) {
                try {

                        int elevators = Integer.parseInt(args[0]);
                        int floors = Integer.parseInt(args[1]);
                        int port = Integer.parseInt(args[2]);

                if (elevators < 2 || elevators > 20) {
                        System.out.println("Σφάλμα: Το πλήθος ανελκυστήρων πρέπει μεταξύ 2-20");
                        return;
                }
                if (floors < 3 || floors > 200) {
                        System.out.println("Σφάλμα: Το πλήθος ορόφων πρέπει μεταξύ 3-200");
                        return;
                }
                if (port < 1024 || port > 65535) {
                        System.out.println("Σφάλμα: Η θύρα πρέπει να είναι μεταξύ 1024-65535");
                        return;
                }

                DispatchStrategy strategy;
                if (args.length >= 4 && args.equalsIgnoreCase("smart")) {
                        strategy = new SmartStrategy();
                } else {
                        strategy = new NearestStrategy();
                }

                BuildingManager buildingManager = new BuildingManager(elevators, floors);
                CentralApiServer server = new CentralApiServer(port, buildingManager);
                server.start();

                } catch (ArrayIndexOutOfBoundsException e) {
                        System.out.println("Error: Λείπουν παράμετροι (απαιτούνται 3 ορίσματα: ανελκυστήρες, όροφοι, θύρα).");
                } catch (NumberFormatException e) {
                        System.out.println("Error: Οι παράμετροι πρέπει να είναι ακέραιοι αριθμοί");
                } catch (Exception e) {
                        System.out.println("Σφάλμα εκκίνησης server: " + e.getMessage());
                }
        }
}
