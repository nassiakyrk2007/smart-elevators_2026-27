package gr.smartelevators.service;

import java.util.ArrayList;
import java.util.List;
import gr.smartelevators.model.ElevatorStatus;

public class ElevatorInfoService {
    public List<ElevatorStatus> getElevators() {
        List<ElevatorStatus> elevators = new ArrayList<>();
        elevators.add(new ElevatorStatus("1", 0, "available"));
        elevators.add(new ElevatorStatus("2", 0, "available"));
        elevators.add(new ElevatorStatus("3", 0, "available"));
        elevators.add(new ElevatorStatus("4", 0, "available"));
        elevators.add(new ElevatorStatus("5", 0, "available"));
        return elevators;

    }

}
