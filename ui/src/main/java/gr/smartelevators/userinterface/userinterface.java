package gr.smartelevators.userinterface;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.Scanner;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;

import common.Passenger_communication;
import gr.smartelevators.controller.UserController;
import gr.smartelevators.model.RequestHistory;

public class userinterface {

    private static final Duration TIMEOUT = Duration.ofSeconds(5);
    private static final HttpClient HTTP_CLIENT = HttpClient.newHttpClient();

    public static void main(String[] args) {
        if (args.length != 3) {
            System.out.println("Usage: java -jar ui.jar <installedFloor> <serverURL> <numberOfFloors>");
            System.out.println("Example: java -jar ui.jar 0 http://localhost:8080 20");
            return;
        }

        int installedFloor;
        int numberOfFloors;
        String centralURL = args[1].replaceAll("/+$", "");

        try {
            installedFloor = Integer.parseInt(args[0]);
            numberOfFloors = Integer.parseInt(args[2]);
        } catch (NumberFormatException e) {
            System.out.println("Error: floors must be whole numbers");
            return;
        }

        if (numberOfFloors < 3 || numberOfFloors > 200) {
            System.out.println("Error: number of floors must be between 3 and 200");
            return;
        }
        int topFloor = numberOfFloors - 1;
        if (installedFloor < 0 || installedFloor > topFloor) {
            System.out.println("Error: installation floor must be between 0 and " + topFloor);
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
            System.out.println("4. View elevators");
            System.out.println("----------------------------------");

            int choice = readInt(scanner, "Choose an option!");

            if (choice == 1) {

                // The origin floor is the floor where the terminal is installed (args[0])
                int fromFloor = installedFloor;
                int toFloor = readFloor(
                        scanner,
                        "Enter your destination floor (0-" + topFloor + ")",
                        topFloor);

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
                        String selectedElevator = sendRequest(centralURL, request);
                        if (selectedElevator != null) {
                            history.addRequest(request);
                            System.out.println("Your request has been registered");
                            System.out.println("Πηγαίνετε στον ανελκυστήρα "
                                    + selectedElevator);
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
            } else if (choice == 4) {
                viewElevators(centralURL);
            } else {
                System.out.println("Invalid option. Please choose 1, 2, 3 or 4");
            }
        }

        scanner.close();
    }

    /**
     * POST {centralURL}/api/requests with {"fromFloor":x,"toFloor":y}.
     * Returns the selectedElevator from the answer, or null if something failed.
     */
    private static String sendRequest(String centralURL, Passenger_communication request) {
        JsonObject body = new JsonObject();
        body.addProperty("fromFloor", request.getCurrent_floor());
        body.addProperty("toFloor", request.getDestination());

        try {
            HttpRequest httpRequest = HttpRequest.newBuilder()
                    .uri(URI.create(centralURL + "/api/requests"))
                    .timeout(TIMEOUT)
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(body.toString()))
                    .build();

            String answer = send(httpRequest);
            if (answer == null) {
                return null;
            }
            JsonElement selected = JsonParser.parseString(answer)
                    .getAsJsonObject().get("selectedElevator");
            if (selected == null || selected.isJsonNull()) {
                System.out.println("Error: central did not select an elevator");
                return null;
            }
            return selected.getAsString();

        } catch (IllegalArgumentException e) {
            System.out.println("Error: invalid central URL (" + centralURL + ")");
        } catch (JsonParseException | IllegalStateException | UnsupportedOperationException e) {
            System.out.println("Error: invalid response from central");
        }
        return null;
    }

    /** GET {centralURL}/api/elevators and print one line per elevator. */
    private static void viewElevators(String centralURL) {
        try {
            HttpRequest httpRequest = HttpRequest.newBuilder()
                    .uri(URI.create(centralURL + "/api/elevators"))
                    .timeout(TIMEOUT)
                    .GET()
                    .build();

            String answer = send(httpRequest);
            if (answer == null) {
                return;
            }
            JsonArray elevators = JsonParser.parseString(answer).getAsJsonArray();
            if (elevators.isEmpty()) {
                System.out.println("No elevators found");
            }
            for (JsonElement element : elevators) {
                JsonObject elevator = element.getAsJsonObject();
                System.out.println("Elevator " + text(elevator, "elevatorId")
                        + " | floor: " + text(elevator, "currentFloor")
                        + " | direction: " + text(elevator, "direction")
                        + " | doors: " + text(elevator, "doorState"));
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: invalid central URL (" + centralURL + ")");
        } catch (JsonParseException | IllegalStateException | UnsupportedOperationException e) {
            System.out.println("Error: invalid response from central");
        }
    }

    private static String send(HttpRequest request) {
        try {
            HttpResponse<String> response =
                    HTTP_CLIENT.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() / 100 != 2) {
                System.out.println("Error: central responded with status " + response.statusCode());
                return null;
            }
            return response.body();
        } catch (IOException e) {
            System.out.println("Error: could not connect to central");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Error: request was interrupted");
        }
        return null;
    }

    private static String text(JsonObject object, String field) {
        JsonElement value = object.get(field);
        return value == null || value.isJsonNull() ? "-" : value.getAsString();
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

    private static int readFloor(Scanner scanner, String message, int topFloor) {
        while (true) {
            int floor = readInt(scanner, message);
            if (floor >= 0 && floor <= topFloor) {
                return floor;
            }
            System.out.println("Invalid floor. Enter a floor between 0 and " + topFloor);
        }
    }
}