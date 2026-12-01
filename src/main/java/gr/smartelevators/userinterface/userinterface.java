package gr.smartelevators.userinterface;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;

import common.Passenger_communication;
import common.Passenger_response;
import gr.smartelevators.controller.UserController;
import gr.smartelevators.model.RequestHistory;

public class userinterface {

    private static final Gson GSON = new Gson();
    private static final HttpClient HTTP_CLIENT = HttpClient.newHttpClient();

    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Error: installation floor is required");
            System.out.println("Usage: java App <installedFloor> [centralURL] [numberOfFloors]");
            return;
        }

        int installedFloor;
        int numberOfFloors = 10; // default when not given (allowed range: 3-200)
        String centralURL = "http://localhost:8080";

        try {
            installedFloor = Integer.parseInt(args[0]);
            if (args.length >= 2) {
                centralURL = args[1];
            }
            if (args.length >= 3) {
                numberOfFloors = Integer.parseInt(args[2]);
            }
        } catch (NumberFormatException e) {
            System.out.println("Error: invalid command line arguments");
            return;
        }

        if (numberOfFloors < 3 || numberOfFloors > 200) {
            System.out.println("Error: number of floors must be between 3 and 200");
            return;
        }
        if (installedFloor < 0 || installedFloor > numberOfFloors) {
            System.out.println("Error: invalid installation floor (must be between 0 and "
                    + numberOfFloors + ")");
            return;
        }

        System.out.println("Installation floor: " + installedFloor);
        System.out.println("Central URL: " + centralURL);
        System.out.println("Number of floors: " + numberOfFloors);

        Scanner scanner = new Scanner(System.in);
        UserController controller = new UserController(numberOfFloors);
        RequestHistory history = new RequestHistory();
        boolean running = true;

        System.out.println("======================================");
        System.out.println("      Welcome to FOITelevators");
        System.out.println("======================================");

        while (running) {

            System.out.println("\nSelect an option:");
            System.out.println("------------------------------");
            System.out.println("1. Create a new request");
            System.out.println("2. Exit");
            System.out.println("3. Request to view history");
            System.out.println("----------------------------------");

            int choice = readInt(scanner, "Choose an option!");

            if (choice == 1) {

                // The origin floor is the floor where the terminal is installed (args[0])
                int fromFloor = installedFloor;
                int toFloor = readFloor(
                        scanner,
                        "Enter your destination floor (0-" + numberOfFloors + ")",
                        numberOfFloors);

                try {
                    Passenger_communication request = controller.createRequest(fromFloor, toFloor);
                    System.out.println("\n==================================");
                    System.out.println("         REQUEST SUMMARY");
                    System.out.println("==================================== ");

                    System.out.println("Current floor " + request.getCurrent_floor());
                    System.out.println("Destination floor " + request.getDestination());

                    int confirmation = 0;
                    while (confirmation != 1 && confirmation != 2) {
                        System.out.println("\n1. Confirm request");
                        System.out.println("2. Cancel request");
                        confirmation = readInt(scanner, "Choose an option ");
                        if (confirmation != 1 && confirmation != 2) {
                            System.out.println("Invalid option. Please choose 1 or 2");
                        }
                    }

                    if (confirmation == 1) {
                        System.out.println("\nREQUEST CONFIRMED");
                        Passenger_response response = sendRequest(centralURL, request);
                        if (response != null) {
                            history.addRequest(request);
                            System.out.println("Your request has been registered");
                            System.out.println("Πηγαίνετε στον ανελκυστήρα "
                                    + response.getElevator_name());
                        }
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
                System.out.println("\n=======================================");
                System.out.println("           REQUEST HISTORY     ");
                System.out.println("=========================================");
                if (history.isEmpty()) {
                    System.out.println("No requests found");
                } else {
                    for (Passenger_communication request : history.getRequests()) {
                        System.out.println("Starting floor: " + request.getCurrent_floor());
                        System.out.println("Destination floor: " + request.getDestination());
                        System.out.println("Status: Confirmed");
                        System.out.println("--------------------------");
                    }
                }
            } else {
                System.out.println("Invalid option. Please choose 1, 2 or 3");
            }
        }

        scanner.close();
    }

    /**
     * Sends the request to the central as JSON (HTTP POST {centralURL}/request)
     * and returns the central's Passenger_response, or null if something failed.
     */
    private static Passenger_response sendRequest(String centralURL, Passenger_communication request) {
        try {
            String base = centralURL.endsWith("/")
                    ? centralURL.substring(0, centralURL.length() - 1)
                    : centralURL;

            HttpRequest httpRequest = HttpRequest.newBuilder()
                    .uri(URI.create(base + "/request"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(GSON.toJson(request)))
                    .build();

            HttpResponse<String> httpResponse =
                    HTTP_CLIENT.send(httpRequest, HttpResponse.BodyHandlers.ofString());

            if (httpResponse.statusCode() != 200) {
                System.out.println("Error: central responded with status " + httpResponse.statusCode());
                return null;
            }

            Passenger_response response = GSON.fromJson(httpResponse.body(), Passenger_response.class);
            if (response == null) {
                System.out.println("Error: empty response from central");
                return null;
            }
            return response;

        } catch (IllegalArgumentException e) {
            System.out.println("Error: invalid central URL (" + centralURL + ")");
        } catch (JsonSyntaxException e) {
            System.out.println("Error: invalid response from central");
        } catch (IOException e) {
            System.out.println("Error: could not connect to central (" + e.getMessage() + ")");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Error: request was interrupted");
        }
        return null;
    }

    private static int readInt(Scanner scanner, String message) {
        while (true) {
            System.out.println(message);
            if (scanner.hasNextInt()) {
                return scanner.nextInt();
            }
            System.out.println("Invalid input. Enter a number");
            scanner.next(); // discard the invalid token
        }
    }

    private static int readFloor(Scanner scanner, String message, int numberOfFloors) {
        while (true) {
            int floor = readInt(scanner, message);
            if (floor >= 0 && floor <= numberOfFloors) {
                return floor;
            }
            System.out.println("Invalid floor. Enter a floor between 0 and " + numberOfFloors);
        }
    }
}