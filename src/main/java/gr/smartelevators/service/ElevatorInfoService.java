package gr.smartelevators.service;

import java.util.ArrayList;
import java.util.List;
import gr.smartelevators.model.ElevatorInfo;

public class ElevatorInfoService {
    public List<ElevatorInfo> getElevators() {
        List<ElevatorInfo> elevators = new ArrayList<>();
        elevators.add(new ElevatorInfo(1, 0, "available"));
        elevators.add(new ElevatorInfo(2, 0, "available"));
        elevators.add(new ElevatorInfo(3, 0, "available"));
        elevators.add(new ElevatorInfo(4, 0, "available"));
        elevators.add(new ElevatorInfo(5, 0, "available"));
        return elevators;

    }

}
