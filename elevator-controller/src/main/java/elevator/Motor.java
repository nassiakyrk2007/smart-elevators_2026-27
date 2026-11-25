package elevator;

import common.Direction_state;

public class Motor {

    private final ElevatorState state;
    private final long floorTravelMs;

    public Motor(ElevatorState state, long floorTravelMs) {
        this.state = state;
        this.floorTravelMs = floorTravelMs;
    }

    public void moveOneFloor(Direction_state dir) throws InterruptedException {
        Thread.sleep(floorTravelMs);
        state.stepFloor(dir);
    }
}
