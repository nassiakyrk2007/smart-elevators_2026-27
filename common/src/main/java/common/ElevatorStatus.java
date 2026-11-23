package common;
public record ElevatorStatus(String elevatorId, int currentFloor, String direction, String doorState) {}