package gr.smartelevators.controller;

import common.Passenger_communication;

public class UserController {

    private static final int MIN_FLOOR = 0;
    private final int max_floor;

    public UserController(int numberOfFloors) {
        this.max_floor = numberOfFloors - 1; // floors are 0 .. numberOfFloors - 1
    }

    public Passenger_communication createRequest(int fromFloor, int toFloor) {
        if (fromFloor < MIN_FLOOR || fromFloor > max_floor) {
            throw new IllegalArgumentException("Invalid current floor");
        }
        if (toFloor < MIN_FLOOR || toFloor > max_floor) {
            throw new IllegalArgumentException("Invalid destination floor");
        }
        if (toFloor == fromFloor) {
            throw new IllegalArgumentException("You are already on this floor");
        }
        return new Passenger_communication(
                fromFloor,
                toFloor,
                System.currentTimeMillis());
    }
}