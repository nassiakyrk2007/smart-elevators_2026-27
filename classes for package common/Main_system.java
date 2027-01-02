public class Main_system{
    private int all_floors;
    private int all_elevators;
    private int speed;
    private int door_duration;
    public Main_system(){}
    public Main_system(int all_floors, int all_elevators, int speed, int door_duration){
        this.all_floors = all_floors;
        this.all_elevators = all_elevators;
        this.speed = speed;
        this.door_duration = door_duration;
    }
    public int getAll_floors(){
        return all_floors;
    }
    public void setAll_floors(int all_floors){
        if (all_floors<3 || all_floors>200){
            throw new IllegalArgumentException("The number of the building's floors belongs in the following range: 3-200");
        }
        this.all_floors = all_floors;
    }
    public int getAll_elevators(){  
        return all_elevators;
    }
    public void setAll_elevators(int all_elevators){
        if (all_elevators <2 || all_elevators>20){
             throw new IllegalArgumentException("The number of elevators belongs in the following range: 2-20");
        }
        this.all_elevators = all_elevators;
    }
    public int getSpeed(){
        return speed;
    }
    public void setSpeed(int speed){
        if (speed<=0){
            throw new IllegalArgumentException ("The elevator speed cannot be a negative number or 0.");
        }
        this.speed = speed;
    }
    public int getDoor_duration(){
        return door_duration;
    }
    public void setDoor_duration(int door_duration){
        if (door_duration<=0){
            throw new IllegalArgumentException ("The duration during which the doors stay open cannot be a negative number or 0.");
        }
        this.door_duration = door_duration;
    }
    @Override
    public string toString(){
        return"The building has" + all_floors + "floors, accomodated by" + all_elevators + "elevators. The speed of each elevator is" + speed + "milliseconds and the doors stay open for" + door_duration + "milliseconds.";
    }
}