package central;

import java.util.ArrayList;
import jva.util.List;
import common.ElevatorStatus;
import java.util.concurrent.ConcurrentHashMap;

public class BuildingManager {
    private final int elevators;
    private final int floors;

    private final ConcurrentHashMap<String, ElevatorStatus> status = new ConcurrentHashMap<>();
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

            status.put(id, new ElevatorStatus());
        }
    }

    public void updateStatus(String elevatorId, ElevatorStatus status) {
        status.put(elevatorId, status);
    }

    public List<ElevatorStatus> getAllStatuses() {
        return new ArrayList<>(status.values());
    }

    public String getElevatorUrls(String elevatorId) {
        return elevatorUrls.get(elevatorId);
    }
}
