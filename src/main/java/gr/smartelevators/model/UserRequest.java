package gr.smartelevators.model;

public class UserRequest {
    private int currentFloor;
    private int destinationFloor;
    public UserRequest(int currentFloor, int destinationFloor) {
        this.currentFloor = currentFloor;
        this.destinationFloor = destinationFloor;
    }
    public int getCurrentFloor() {
        return currentFloor;
    }
    public int getDestinationFloor() {
        return destinationFloor;
    
    }
}
