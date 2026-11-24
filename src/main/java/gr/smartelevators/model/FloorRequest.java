package gr.smartelevators.model;

public class FloorRequest {
    private int fromFloor;
    private int toFloor;
    public FloorRequest(int fromFloor, int toFloor) {
        this.fromFloor = fromFloor;
        this.toFloor = toFloor;
    }
    public int getfromFloor() {
        return fromFloor;
    }
    public int gettoFloor() {
        return toFloor;
    
    }
}
