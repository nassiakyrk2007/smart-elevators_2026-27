package central;
import common.ElevatorStatus;
import common.FloorRequest;
import java.util.List;
public interface DispatchStrategy {
   String selectElevator(List<ElevatorStatus> elevators, FloorRequest request);
}
