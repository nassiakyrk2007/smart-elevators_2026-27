package central;

import com.google.gson.Gson;
import com.sun.net.httpserver.HttpServer;
import common.DispatchResponse;
import common.PassengerRequest;
import common.ElevatorStatus;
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

    public ClientApiServer(int port, BuildingManager buildingManager, ElevatorClient elevatorClient) {
        this.port = port;
        this.buildingManager = buildingManager;
        this.elevatorClient = elevatorClient;
    }

    public void start() throws IOException {
        HttpServer server = HttpServercreate(new InetSocketAddress(port), 0);

        server.createContext("/request", exchange -> {
            if ("POST".equalsIgnoreCase(exchange.getRequestMethod())) {
                PassengerRequest request = gson.fromJson(
                        new InputStreamReader(exchange.getRequestBody(), StandardCharsets.UTF_8),
                        PassengerRequest.class
                );

                String chosenElevatorId = "A";
                String url = buildingManager.getElevatorUrls(chosenElevatorId);
                elevatorClient.sendMoveCommand(url, request);

                DispatchResponse response = new DispatchResponse(chosenElevatorId);
                sendJsonResponse(exchange, 200, gson.toJson(response));

                byte[] bytes = jsonResponse.getBytes(StandardCharsets.UTF_8);
                exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
                exchange.getResponseHeaders(200, bytes.length);
                OutputStream os = exchange.getResponseBody();
                os.write(bytes);
                os.close();
            }
        });

        server.createContext("/elevator/status", exchange -> {
            if ("POST".equalsIgnoreCase(exchange.getRequestMethod())) {
                ElevatorStatus status = gson.fromJson(
                        new InputStreamReader(exchange.getRequestBody(), StandardCharset.UTF_8),
                        ElevatorStatus.class
                );

                buildingManager.updateStatus(status.getElevatorId(), status);
                String jsonResponse = "{\"status\":\"ok\"}";

                byte[] bytes = jsonResponse.getBytes(StandardCharsets.UTF_8);
                exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
                exchange.getResponseHeaders(200, bytes.length);
                OutputStream os = exchange.getResponseBody();
                os.write(bytes);
                os.close();
            }
        });

        server.createContext("/status", exchnage -> {
            if ("GET".equalsIgnoreCase(exchange.getRequestMethod())) {
                String jsonList = gson.toJson(buildingManager.getAllStatuses());

                byte[] bytes = jsonList.getBytes(StandardCharsets.UTF_8);
                exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
                exchange.getResponseHeaders(200, bytes.length);
                OutputStream os = exchange.getResponseBody();
                os.write(bytes);
                os.close();
            }
        });
    }
}
