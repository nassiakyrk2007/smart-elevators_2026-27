import java.util.ArrayList;
import java.util.List;
public class Movement_state {
    private String elevator_name;
    private int current_floor;
    private Direction_state direction;
    private boolean doors_status;
    private List<Integer> stopsToEnd;
    public Movement_state(){
        this.stopsToEnd = new ArrayList<>();
    }
    public Movement_state (String elevator_name, int current_floor, Direction_state direction, boolean doors_status, List<Integer> stopsToEnd){
        this.elevator_name = elevator_name;
        this.current_floor = current_floor;
        this.direction = direction;
        this.doors_status = doors_status;
        if (stopsToEnd != null){
            this.stopsToEnd = stopsToEnd;
        } else {
            this.stopsToEnd = new ArrayList<>();
        }
    }
    public String getElevator_name(){
        return elevator_name;
    }
    public void setElevator_name(String elevator_name){
        this.elevator_name = elevator_name;
    }
    public int getCurrent_floor(){
        return current_floor;
    }
    public void setCurrent_floor(int current_floor){
        this.current_floor = current_floor;
    }
    public Direction_state getDirection_state(){
        return direction;
    }
    public void setDirection_state(Direction_state direction){
        this.direction = direction;
    }
    public boolean openDoors(){
        return doors_status;
    }
    public boolean setDoorsOpen(boolean doors_status){
        this.doors_status = doors_status;
    }
    public List<Integer> getStopsToEnd() {
        return stopsToEnd;
    }
    public void setStopsToEnd(List<Integer> stopsToEnd) {
        if (stopsToEnd != null) {
            this.stopsToEnd = stopsToEnd;
        } else {
            this.stopsToEnd = new ArrayList<>();
        }
    }
    @Override 
    public String toString(){
        return "Elevator" + elevator_name + "is currently on floor" + current_floor + ", will be moving" + direction + ". The doors are now" + doors_status + "and the elevator will stop on the following floors" + stopsToEnd + ".";
    }
}