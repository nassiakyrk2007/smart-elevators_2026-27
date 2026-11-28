package central;
import common.MovementState;
import common.Passenger_Communication;
import java.util.List;
public class NearestStrategy implements DispatchStrategy {
    @Override
    public String selectElevator(List<MovementState> elevators, Passenger_Communication request) {
        if (elevators == null || elevators.isEmpty() || request == null) {
            return null;
        }
        int pickupFloor = request.getCurrentFloor();
        MovementState best = null;
        int minDistance = Integer.MAX_VALUE;

        for (MovementState elevator : elevators) {
            if (elevator == null) {
                continue;
            }

            int distance = Math.abs(elevator.getCurrentFloor() - pickupFloor);
            if (distance < minDistance) {
                minDistance = distance;
                best = elevator;
            }
        }

        return best != null ? best.getElevator_name() : null;
    }
}

