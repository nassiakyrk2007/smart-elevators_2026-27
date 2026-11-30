package central;

import com.google.gson.Gson;
import common.Passenger_communication;
import common.Movement_state;
import common.System_command;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ElevatorClient {
    private final HttpClient client = HttpClient.newHttpClient();
    private final Gson gson = new Gson();

    public void sendMoveCommand(String elevatorUrl,String elevatorId Passenger_communication request) {
        try {
            System_command command = new System_command(
                    request.getCurrent_floor(),
                    request.getDestination()
            );
            String jsonBody = gson.toJson(command);

            HttpRequest.Builder builder = HttpRequest.newBuilder();
            builder.uri(URI.create(elevatorUrl + "/elevators/" + elevatorId + "/commands"));
            builder.header("Content-Type", "application/json");
            builder.POST(HttpRequest.BodyPublishers.ofString(jsonBody));
            builder.build();

            HttpResponse<String> response = client.send(httpRequest, HttpResponse.BodyHandlers.ofString());
            System.out.println("Εντολή στάλθηκε στον ανελκυστήρα " + elevatorId + " (Status: " + response.statusCode() + ")");
        } catch (Exception e) {
            System.out.println("Σφάλμα αποστολής εντολής στον ανελκυστήρα " + elevatorId + ": " + e.getMessage());
        }
    }

    public Movement_state getElevatorState(String elevatorUrl, String elevatorId) {
        try{
            HttpRequest httpRequest = HttpRequest.newBuilder()
                    .uri(URI.create(elevatorUrl + "/elevators/" + elevatorId + "/state"))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(httpRequest, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() ==200) {
                return gson.fromJson(response.body(), Movement_state.class);
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        return null;
    }
}
