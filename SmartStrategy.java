package central;
import common.ElevatorStatus;
import common.FloorRequest;
import java.util.List;

public class SmartStrategy implements DispatchStrategy {

    private static final double STOP_PENALTY = 2.0;      
    private static final double WRONG_WAY_PENALTY = 10.0; 

    @Override
    public String selectElevator(List<ElevatorStatus> elevators, FloorRequest request) {
        if (elevators == null || elevators.isEmpty() || request == null) {
            return null;
        }

        ElevatorStatus best = null;
        double bestScore = Double.MAX_VALUE;

        for (ElevatorStatus elevator : elevators) {
            if (elevator == null) continue;

            double score = calculateScore(elevator, request);
            if (score < bestScore) {
                bestScore = score;
                best = elevator;
            }
        }
        return best != null ? best.getElevatorId() : null;
    }

    private double calculateScore(ElevatorStatus elevator, FloorRequest request) {
        int currentFloor = elevator.getCurrentFloor();
        int pickupFloor = request.getCurrentFloor();
        int destinationFloor = request.getDestinationFloor();

        double score = Math.abs(currentFloor - pickupFloor);
        score += STOP_PENALTY * elevator.getPendingStops();
        String requestDir = destinationFloor > pickupFloor ? "UP" : "DOWN";
        String elevDir = String.valueOf(elevator.getDirection()); 

        if (!"IDLE".equals(elevDir)) {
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

