package central;

import com.google.gson.Gson;
import common.Passenger_communication;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ElevatorClient {
    private final HttpClient client = HttpClient.newHttpClient();
    private final Gson gson = new Gson();

    public void sendMoveCommand(String elevatorUrl, Passenger_communication request) {
        try {
            String jsonBody = gson.toJson(request);

            HttpRequest.Builder builder = HttpRequest.newBuilder();
            builder.uri(URI.create(elevatorUrl + "/move"));
            builder.header("Content-Type", "application/json");
            builder.POST(HttpRequest.BodyPublishers.ofString(jsonBody));

            HttpRequest httpRequest = builder.build();
            HttpResponse<String> response = client.send(httpRequest, HttpResponse.BodyHandlers.ofString());
            System.out.println(response.statusCode());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
