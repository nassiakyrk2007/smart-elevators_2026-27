package common;
public record ElevatorStatus(String elevatorId, int currentFloor, String direction, String doorState) {}
//ElevatorStats= id, Τρέχων όροφος, κατεύθυνση(UP/DOWN), Κατάσταση πόρτας(OPEN/CLOSED)
