package central;
import common.ElevatorStatus;
import common.FloorRequest;
import java.util.List;
public class NearestStrategy implements DispatchStrategy {
    @Override
    public String selectElevator(List<ElevatorStatus> elevators, FloorRequest request) {
        if (elevators == null || elevators.isEmpty() || request == null) {
            return null;
        }
        int pickupFloor = request.getCurrentFloor();
        ElevatorStatus best = null;
        int minDistance = Integer.MAX_VALUE;

        for (ElevatorStatus elevator : elevators) {
            if (elevator == null) {
                continue;
            }

            int distance = Math.abs(elevator.getCurrentFloor() - pickupFloor);
            if (distance < minDistance) {
                minDistance = distance;
                best = elevator;
            }
        }

        return best != null ? best.getElevatorId() : null;
    }

