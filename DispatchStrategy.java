package central;
import common.MovementState;
import common.Passenger_Communication;
import java.util.List;
public interface DispatchStrategy {
   String selectElevator(List<MovementState> elevators, Passenger_Communication request);
}
