package elevator;

import com.google.gson.Gson;
import common.Elevator_status;
import common.Status_of_importance;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

/**
 * Στέλνει στο σύστημα αξιολόγησης (POST /events) ένα Status_of_importance κάθε φορά που
 * ο ανελκυστήρας παραλαμβάνει ή αποβιβάζει επιβάτη. Δεν μπλοκάρει τον ανελκυστήρα και,
 * αν το evaluation δεν τρέχει, αγνοεί σιωπηλά το σφάλμα.
 */
public class EvaluationNotifier {

    public static final String DEFAULT_URL = "http://localhost:8090/events";

    private final String url;
    private final String elevatorName;
    private final HttpClient client;
    private final Gson gson = new Gson();

    /** url == null -> ανενεργό (π.χ. για τεστ). */
    public EvaluationNotifier(String url, String elevatorName) {
        this.url = url;
        this.elevatorName = elevatorName;
        this.client = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(2)).build();
    }

    public void notifyPickup(int floor) {
        send(floor, Elevator_status.ARRIVAL_FOR_PICKUP);
    }

    public void notifyDropoff(int floor) {
        send(floor, Elevator_status.ARRIVAL_AT_DESTINATION);
    }

    private void send(int floor, Elevator_status status) {
        if (url == null) {
            return;
        }
        Status_of_importance event =
                new Status_of_importance(elevatorName, floor, System.currentTimeMillis(), status);
        try {
            HttpRequest request = HttpRequest.newBuilder(URI.create(url))
                    .timeout(Duration.ofSeconds(2))
                    .header("Content-Type", "application/json; charset=utf-8")
                    .POST(HttpRequest.BodyPublishers.ofString(gson.toJson(event)))
                    .build();
            client.sendAsync(request, HttpResponse.BodyHandlers.discarding())
                    .exceptionally(e -> null);
        } catch (RuntimeException e) {
            // κακό URL ή κάτι παρόμοιο: ο ανελκυστήρας δεν πρέπει να σταματήσει εξαιτίας του evaluation
        }
    }
}
