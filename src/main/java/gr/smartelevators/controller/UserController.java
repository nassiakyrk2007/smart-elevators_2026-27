package gr.smartelevators.controller;

import gr.smartelevators.model.UserRequest;

public class UserController {
    private static final int min_floor = 0;
    private static final int max_floor = 10;

    public UserRequest createRequest(int currentFloor, int destinationFloor) {
        // an yparxei o orofos pou eimaste twra
        if (currentFloor < min_floor || currentFloor > max_floor) {
            throw new IllegalArgumentException("Invalid current floor");
        }
        // an yparxei o orofos pou theloume na pame
        if (destinationFloor > max_floor || destinationFloor < min_floor) {
            throw new IllegalArgumentException("Invalid destination floor");
        }
        // ama einai hdh ston orofo pou thelei na paei
        if (destinationFloor == currentFloor) {
            throw new IllegalArgumentException("You are already on this floor");
        }
        return new UserRequest(currentFloor, destinationFloor);
    }
}