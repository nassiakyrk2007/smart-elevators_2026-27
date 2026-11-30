package central;

import java.util.ArrayList;
import java.util.List;
import common.Movemen_state;
import java.util.concurrent.ConcurrentHashMap;

public class BuildingManager {
    private final int elevators;
    private final int floors;

    private final ConcurrentHashMap<String, Movement_state> statuses = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, String> elevatorUrls = new ConcurrentHashMap<>();

    public BuildingManager(int elevators, int floors) {
        this.elevators = elevators;
        this.floors = floors;
        initializeElevators();
    }

    private void initializeElevators() {
        for (int i = 0; i < elevators; i++) {
            String id = String.valueOf((char) ('A' + i));
            int port =  8081 + i;
            elevatorUrls.put(id, "http://localhost:" + port);
        }
    }

    public void updateStatus(String elevatorId, Movement_state status) {
        statuses.put(elevatorId, status);
    }

    public List<Movement_state> getAllStatuses() {
        return new ArrayList<>(statuses.values());
    }

    public String getElevatorUrls(String elevatorId) {
        return elevatorUrls.get(elevatorId);
    }
}
