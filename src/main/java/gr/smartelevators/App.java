package gr.smartelevators;

import gr.smartelevators.model.UserRequest;;

public class App {
    public static void main(String[] args) {
        UserRequest request = new UserRequest(2, 7);
        System.out.println("Current floor " + request.getCurrentFloor());
        System.out.println("Destination floor " + request.getDestinationFloor());
    }
}
