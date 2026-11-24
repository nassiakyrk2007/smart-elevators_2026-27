package central;

import com.google.gson.Gson;
import com.sun.net.httpserver.HttpServer;
import common.Passenger_response;
import common.Passenger_communication;
import common.Elevator_status;
import java.io.OutputStream;
import java.io.InputStreamReader;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;


public class CentralApiServer {
    private final BuildingManager buildingManager;
    private final int port;
    private final ElevatorClient elevatorClient;
    private final Gson gson = new Gson();

    public CentralApiServer(int port, BuildingManager buildingManager) {
        this.port = port;
        this.buildingManager = buildingManager;
        this.elevatorClient = new ElevatorClient();
    }

    public void start() throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);

        server.createContext("/request", exchange -> {
            if ("POST".equalsIgnoreCase(exchange.getRequestMethod())) {
                Passenger_communication request = gson.fromJson(
                        new InputStreamReader(exchange.getRequestBody(), StandardCharsets.UTF_8),
                        Passenger_communication.class
                );

                String chosenElevatorId = "A";
                String url = buildingManager.getElevatorUrls(chosenElevatorId);
                elevatorClient.sendMoveCommand(url, request);

                Passenger_response response = new Passenger_response(chosenElevatorId, 0);
                String jsonResponse = gson.toJson(response);

                byte[] bytes = jsonResponse.getBytes(StandardCharsets.UTF_8);
                exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
                exchange.sendResponseHeaders(200, bytes.length);
                OutputStream os = exchange.getResponseBody();
                os.write(bytes);
                os.close();
            }
        });

        server.createContext("/elevator/status", exchange -> {
            if ("POST".equalsIgnoreCase(exchange.getRequestMethod())) {
                Elevator_status status = gson.fromJson(
                        new InputStreamReader(exchange.getRequestBody(), StandardCharsets.UTF_8),
                        Elevator_status.class
                );

                buildingManager.updateStatus("A", status);
                String jsonResponse = "{\"status\":\"ok\"}";

                byte[] bytes = jsonResponse.getBytes(StandardCharsets.UTF_8);
                exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
                exchange.sendResponseHeaders(200, bytes.length);
                OutputStream os = exchange.getResponseBody();
                os.write(bytes);
                os.close();
            }
        });

        server.createContext("/status", exchange -> {
            if ("GET".equalsIgnoreCase(exchange.getRequestMethod())) {
                String jsonList = gson.toJson(buildingManager.getAllStatuses());

                byte[] bytes = jsonList.getBytes(StandardCharsets.UTF_8);
                exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
                exchange.sendResponseHeaders(200, bytes.length);
                OutputStream os = exchange.getResponseBody();
                os.write(bytes);
                os.close();
            }
        });
    }
}
