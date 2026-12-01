package common;

public class Passenger_communication {

    private int current_floor;
    private int destination;
    private long request_time;

    public Passenger_communication() {}

    public Passenger_communication(
            int current_floor,
            int destination,
            long request_time) {

        this.current_floor = current_floor;
        this.destination = destination;
        this.request_time = request_time;
    }

    public int getCurrent_floor() {
        return current_floor;
    }

    public void setCurrent_floor(int current_floor) {
        this.current_floor = current_floor;
    }

    public int getDestination() {
        return destination;
    }

    public void setDestination(int destination) {
        this.destination = destination;
    }

    public long getRequest_time() {
        return request_time;
    }

    public void setRequest_time(long request_time) {
        this.request_time = request_time;
    }

    @Override
    public String toString() {
        return "The passenger requested to be transferred from floor "
                + current_floor + " to floor " + destination
                + " at " + request_time + ".";
    }
}