package elevator;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import common.System_command;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.concurrent.Executors;

/**
 * REST server ενός ανελκυστήρα (ένας server ανά ανελκυστήρα, δικό του port).
 *
 *   GET  /elevators/{id}/state      -> 200 + Movement_state (JSON)
 *   POST /elevators/{id}/commands   -> body: System_command, π.χ. {"starting_floor":3,"ending_floor":7}
 *                                      (ο ανελκυστήρας πάει πρώτα στον 3 και μετά στον 7)
 *                                      ή απλά {"toFloor":5} (μία στάση)
 *                                   -> 200 + η νέα κατάσταση, 400 για άκυρο σώμα/όροφο, 404 για άλλο id
 *
 * Το {id} πρέπει να είναι το γράμμα αυτού του ανελκυστήρα.
 */
public class ElevatorApiServer {

    static final String ELEVATORS_ROOT = "/elevators/";
    static final String ACTION_STATE = "state";
    static final String ACTION_COMMANDS = "commands";

    private final ElevatorUnit elevator;
    private final String elevatorId;
    private final int port;
    private final Gson gson = new Gson();
    private HttpServer server;

    public ElevatorApiServer(ElevatorUnit elevator, String elevatorId, int port) {
        this.elevator = elevator;
        this.elevatorId = elevatorId;
        this.port = port;
    }

    public void start() throws IOException {
        server = HttpServer.create(new InetSocketAddress(port), 0);
        server.createContext(ELEVATORS_ROOT, this::handle);
        server.setExecutor(Executors.newFixedThreadPool(4));
        server.start();
    }

    public void stop() {
        if (server != null) {
            server.stop(0);
        }
    }

    private void handle(HttpExchange ex) throws IOException {
        try {
            // διαδρομή: /elevators/{id}/{action}
            String[] parts = ex.getRequestURI().getPath().split("/");
            if (parts.length != 4) {
                send(ex, 404, Map.of("error", "Άγνωστη διαδρομή"));
                return;
            }
            if (!parts[2].equalsIgnoreCase(elevatorId)) {
                send(ex, 404, Map.of("error", "Άγνωστος ανελκυστήρας: " + parts[2]));
                return;
            }
            switch (parts[3]) {
                case ACTION_STATE -> handleState(ex);
                case ACTION_COMMANDS -> handleCommand(ex);
                default -> send(ex, 404, Map.of("error", "Άγνωστη διαδρομή"));
            }
        } finally {
            ex.close();
        }
    }

    private void handleState(HttpExchange ex) throws IOException {
        if (!"GET".equals(ex.getRequestMethod())) {
            send(ex, 405, Map.of("error", "Χρησιμοποίησε GET"));
            return;
        }
        send(ex, 200, elevator.getStatus());
    }

    private void handleCommand(HttpExchange ex) throws IOException {
        if (!"POST".equals(ex.getRequestMethod())) {
            send(ex, 405, Map.of("error", "Χρησιμοποίησε POST"));
            return;
        }
        JsonObject json;
        try {
            JsonElement parsed = JsonParser.parseString(readBody(ex));
            if (!parsed.isJsonObject()) {
                send(ex, 400, Map.of("error", "Το σώμα πρέπει να είναι JSON αντικείμενο"));
                return;
            }
            json = parsed.getAsJsonObject();
        } catch (JsonParseException e) {
            send(ex, 400, Map.of("error", "Μη έγκυρο JSON"));
            return;
        }

        try {
            if (json.has("starting_floor") && json.has("ending_floor")) {
                System_command command = gson.fromJson(json, System_command.class);
                elevator.addTrip(command.getStartingfloor(), command.getEndingfloor());
            } else if (json.has("toFloor")) {
                elevator.addStop(json.get("toFloor").getAsInt());
            } else {
                send(ex, 400, Map.of("error", "Λείπουν τα πεδία starting_floor και ending_floor (ή toFloor)"));
                return;
            }
        } catch (IllegalArgumentException | ClassCastException | IllegalStateException | JsonParseException e) {
            // IllegalArgumentException: όροφος εκτός ορίων. Οι υπόλοιπες: το πεδίο δεν ήταν αριθμός.
            send(ex, 400, Map.of("error", e.getMessage() == null ? "Άκυρη εντολή" : e.getMessage()));
            return;
        }
        send(ex, 200, elevator.getStatus());
    }

    private String readBody(HttpExchange ex) throws IOException {
        try (InputStream in = ex.getRequestBody()) {
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    private void send(HttpExchange ex, int code, Object body) throws IOException {
        byte[] bytes = gson.toJson(body).getBytes(StandardCharsets.UTF_8);
        ex.getResponseHeaders().set("Content-Type", "application/json; charset=utf-8");
        ex.sendResponseHeaders(code, bytes.length);
        try (OutputStream out = ex.getResponseBody()) {
            out.write(bytes);
        }
    }
}
