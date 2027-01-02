public class Status_of_importance {
    private string elevator_name;
    private int floor;
    private long timestamp;
    private Elevator_status elevator_status;
    public Status_of_importance() {}
    public Status_of_importance(string elevator_name, int floor, long timestamp, Elevator_status elevator_status) {
        this.elevator_name = elevator_name;
        this.floor = floor;
        this.timestamp = timestamp;
        this.elevator_status = elevator_status;
    }
    public string getElevator_name(){
        return elevator_name;
    }
    public void setElevator_name(string elevator_name){
        this.elevator_name = elevator_name;
    }
    public int getFloor(){
        return floor;
    }
    public void setFloor(int floor){
        this.floor = floor;
    }
    public long getTimestamp(){
        return timestamp;
    }
    public void setTimestamp(long timestamp){
        this.timestamp = timestamp;
    }
    public Elevator_status getElevator_status(){
        return elevator_status;
    }
    public Elevator_status setElevator_status(Elevator_status elevator_status){
        this.elevator_status = elevator_status;
    }
    @Override
    public string toString(){
       return "Elevator" + elevator_name + "arrived on floor" + floor + "at" + timestamp + ". The current state of the elevator is the following:" + elevator_status + "!";
    }
}