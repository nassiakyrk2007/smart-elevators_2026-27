package gr.smartelevators.model;

public class ElevatorInfo {
    private int elevatorId;
    private int currentFloor;
    private String status;

    public ElevatorInfo(int elevatorId, int currentFloor, String status) {
        this.elevatorId = elevatorId;
        this.currentFloor = currentFloor;
        this.status = status;
    }
    public int getElevatorId() {
        return elevatorId;
    }
    public int getCurrentFloor() {
        return currentFloor;
    }
    public String getStatus() {
        return status;
    }
}
