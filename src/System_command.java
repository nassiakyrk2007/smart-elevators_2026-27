package common;
public class System_command {
    private int starting_floor;
    private int ending_floor;
    public System_command(){}
    public System_command(int starting_floor, int ending_floor){
        this.starting_floor = starting_floor;
        this.ending_floor = ending_floor;
    }
    public int getStartingfloor(){
        return starting_floor;
    }
    public void setStartingfloor(int starting_floor){
        this.starting_floor = starting_floor;
    }
    public int getEndingfloor(){
        return ending_floor;
    }
    public void setEndingfloor(int ending_floor){
        this.ending_floor = ending_floor;
    }
    @Override
    public String toString(){
        return "Passenger was picked up from floor number" + starting_floor + "and dropped off on floor" + ending_floor + "successfully!";
    }
}
