package gr.smartelevators.model;

import java.util.ArrayList;
import java.util.List;
import common.Passenger_communication;

public class RequestHistory {
    private List<Passenger_communication> requests;

    public RequestHistory() {
        requests = new ArrayList<>();
    }

    public void addRequest(Passenger_communication request) {
        requests.add(request);
    }

    public List<Passenger_communication> getRequests() {
        return requests;
    }

    public boolean isEmpty() {
        return requests.isEmpty();
    }
}
