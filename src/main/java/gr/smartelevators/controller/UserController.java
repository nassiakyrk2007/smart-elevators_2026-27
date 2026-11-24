package gr.smartelevators.controller;

import gr.smartelevators.model.FloorRequest;

public class UserController {
    private static final int min_floor = 0;
    private static final int max_floor = 10;

    public FloorRequest createRequest(int fromFloor, int toFloor) {
        // an yparxei o orofos pou eimaste twra
        if (fromFloor < min_floor || toFloor > max_floor) {
            throw new IllegalArgumentException("Invalid current floor");
        }
        // an yparxei o orofos pou theloume na pame
        if (toFloor > max_floor || toFloor < min_floor) {
            throw new IllegalArgumentException("Invalid destination floor");
        }
        // ama einai hdh ston orofo pou thelei na paei
        if (toFloor == fromFloor) {
            throw new IllegalArgumentException("You are already on this floor");
        }
        return new FloorRequest(fromFloor, toFloor);
    }
}