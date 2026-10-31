package gr.smartelevators.userinterface;

import java.util.Scanner;
import gr.smartelevators.controller.UserController;
import gr.smartelevators.model.UserRequest;
import gr.smartelevators.service.ElevatorInfoService;
import gr.smartelevators.model.ElevatorInfo;
import java.util.List;
import gr.smartelevators.model.RequestHistory;;

public class userinterface {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UserController controller = new UserController();
        RequestHistory history = new RequestHistory();
        ElevatorInfoService elevatorService = new ElevatorInfoService();
        boolean running = true;
       System.out.println("======================================");
       System.out.println("      Welcome to FOITelevators");
       System.out.println("======================================");
            
             while (running) {
         
            System.out.println("\nSelect an option:");
            System.out.println("------------------------------");
            System.out.println("1. Create a new request");
            System.out.println("2. Exit");
            System.out.println("3. View elevators");
            System.out.println("4. Request to view history");
            System.out.println("----------------------------------");

            int choice = readInt(scanner, "Choose an option!");

            if (choice == 1) {

                int currentFloor = readFloor(scanner, "Enter your current floor (0-10) ");
                int destinationFloor = readFloor(scanner, "Enter your destination floor (0-10) ");

                try {
                    UserRequest request = controller.createRequest(
                            currentFloor, destinationFloor);
                    System.out.println("\n==================================");
                    System.out.println("         REQUEST SUMMARY");
                    System.out.println("==================================== ");
                   
                    System.out.println("Current floor " + request.getCurrentFloor());
                    System.out.println("Destination floor " + request.getDestinationFloor());
                   
                   int confirmation = 0; 
                   while (confirmation !=1 && confirmation != 2) {
                    System.out.println("\n1. Confirm request");
                    System.out.println("2. Cancel request");
                    confirmation = readInt(scanner, "Choose an option ");
                    if (confirmation != 1 && confirmation != 2) {
                        System.out.println("Invalid option. Please choose 1 or 2");
                    }
                   }
                    if (confirmation == 1) {
                        System.out.println("\nREQUEST CONFIRMED");
                        history.addRequest(request);
                        System.out.println("Your request has been registered");
                    } else {
                        System.out.println("\nREQUEST CANCELLED");
                        System.out.println("Your request wasn't registered");
                    
                    }
                } catch (IllegalArgumentException e) {
                    System.out.println("Error " + e.getMessage());
                }
            } else if (choice == 2) {
                running = false;
                System.out.println("Thank you for using smart elevators");
            } else if (choice == 3) {
                List<ElevatorInfo> elevetors = elevatorService.getElevators();
                System.out.println("\n elevator information:    ");
                for (ElevatorInfo elevator : elevetors) {
                    System.out.println(
                            "Elevator " + elevator.getElevatorId()
                                    + " | Floor " + elevator.getCurrentFloor()
                                    + " | Status " + elevator.getStatus());
                }

            } else if (choice == 4) {
                System.out.println("\n=======================================");
                System.out.println("           REQUEST HISTORY     ");
                System.out.println("=========================================");
                if (history.isEmpty()) {
                    System.out.println("No requests found");
                } else {
                  
                    for (UserRequest request : history.getRequests()) {
                        System.out.println("Starting floor: " + request.getCurrentFloor());
                        System.out.println("Destination floor: " + request.getDestinationFloor());
                        System.out.println("Status: Confirmed");
                        System.out.println("--------------------------");
                    }
                    
                }
              } else {
                  System.out.println("Invalid option. Please choose 1 or 2 or 3 or 4");
            }
            
                
            
        }

        scanner.close();
    }

    private static int readInt(Scanner scanner, String message) {
        while (true) {
            System.out.println(message);
            if (scanner.hasNextInt()) {
                return scanner.nextInt();
            }
            System.out.println("Invalid input. Enter a number");
            scanner.nextLine();

        }
    }

    private static int readFloor(Scanner scanner, String message) {
        while (true) {
            int floor = readInt(scanner, message);
            if (floor >= 0 && floor <= 10) {
                return floor;

            }
            System.out.println("Invalid floor. Enter a floor between 0 and 10");
        }
    }

}
