package gr.smartelevators.model;
import java.util.ArrayList;
import java.util.List;

public class RequestHistory {
    private List<FloorRequest> requests;

    public RequestHistory() {
        requests = new ArrayList<>();
    }
    public void addRequest(FloorRequest request) {
        requests.add(request);
    }
    public List<FloorRequest> getRequests() {
        return requests;
    }
    public boolean isEmpty() {
        return requests.isEmpty();
    }
}
