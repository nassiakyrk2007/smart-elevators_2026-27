package gr.smartelevators.model;

public class ElevatorStatus {
    private String elevatorID;
    private int fromFloor;
    private String direction;
    private String doorStatus;

    public ElevatorStatus(String elevatorID, int fromFloor, String doorStatus) {
        this.elevatorID = elevatorID;
        this.fromFloor = fromFloor;
        this.doorStatus = doorStatus;
    }
    public String getElevatorID() {
        return elevatorID;
    }
    public int getfromFloor() {
        return fromFloor;
    }
    public String getdoorStatus() {
        return doorStatus;
    }
    public String getdirection() {
        return direction;
    }

}
