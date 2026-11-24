package gr.smartelevators;

import gr.smartelevators.model.FloorRequest;;

public class App {
    public static void main(String[] args) {
        FloorRequest request = new FloorRequest(2, 7);
        System.out.println("Current floor " + request.getfromFloor());
        System.out.println("Destination floor " + request.gettoFloor());
    }
}
