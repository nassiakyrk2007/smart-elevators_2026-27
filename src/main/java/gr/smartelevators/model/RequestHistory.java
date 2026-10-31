package gr.smartelevators.model;
import java.util.ArrayList;
import java.util.List;

public class RequestHistory {
    private List<UserRequest> requests;

    public RequestHistory() {
        requests = new ArrayList<>();
    }
    public void addRequest(UserRequest request) {
        requests.add(request);
    }
    public List<UserRequest> getRequests() {
        return requests;
    }
    public boolean isEmpty() {
        return requests.isEmpty();
    }
}
