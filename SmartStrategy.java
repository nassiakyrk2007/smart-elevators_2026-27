package central;
import common.MovementState;
import common.Passenger_Communication;
import java.util.List;

public class SmartStrategy implements DispatchStrategy {

    private static final double STOP_PENALTY = 2.0;      
    private static final double WRONG_WAY_PENALTY = 10.0; 

    @Override
    public String selectElevator(List<MovementState> elevators, Passenger_Communication request) {
        if (elevators == null || elevators.isEmpty() || request == null) {
            return null;
        }

        MovementState best = null;
        double bestScore = Double.MAX_VALUE;

        for (MovementState elevator : elevators) {
            if (elevator == null) continue;

            double score = calculateScore(elevator, request);
            if (score < bestScore) {
                bestScore = score;
                best = elevator;
            }
        }
        return best != null ? best.getElevator_name() : null;
    }

    private double calculateScore(MovementState elevator, Passenger_Communication request) {
        int currentFloor = elevator.getCurrentFloor();
        int pickupFloor = request.getCurrentFloor();
        int destinationFloor = request.getDestinationFloor();

        double score = Math.abs(currentFloor - pickupFloor);
        score += STOP_PENALTY * elevator.getStopsToEnd().size();
        String requestDir = destinationFloor > pickupFloor ? "UP" : "DOWN";
        String elevDir = String.valueOf(elevator.getDirection()); 

        if (!Direction_state.IMMOBILE.equals(elevDir)) {
            boolean approaching =
                ("UP".equals(elevDir) && currentFloor <= pickupFloor) ||
                ("DOWN".equals(elevDir) && currentFloor >= pickupFloor);
            boolean sameDirection = elevDir.equals(requestDir);
            if (!approaching || !sameDirection) {
                score += WRONG_WAY_PENALTY;
            }
        }
        return score;
    }
}

