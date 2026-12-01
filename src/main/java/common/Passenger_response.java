package common;

public class Passenger_response {

    private String elevator_name;
    private int wait_duration;

    public Passenger_response() {}

    public Passenger_response(
            String elevator_name,
            int wait_duration) {

        this.elevator_name = elevator_name;
        this.wait_duration = wait_duration;
    }

    public String getElevator_name() {
        return elevator_name;
    }

    public void setElevator_name(String elevator_name) {
        this.elevator_name = elevator_name;
    }

    public int getWait_duration() {
        return wait_duration;
    }

    public void setWait_duration(int wait_duration) {
        this.wait_duration = wait_duration;
    }

    @Override
    public String toString() {
        return "Elevator " + elevator_name
                + " will be here in "
                + wait_duration + " seconds!";
    }
}
