package io.github.cleverelevator.elevator;

public class ElevatorStatusDto {
    //This class is for elevator status, operating state, doors, current floor and more
    private String elevatorId;
    private String operatingState;
    private int currentFloor;
    private String direction;
    private String doorState;
    private double currentWeightKg;

    public ElevatorStatusDto() {}

    public ElevatorStatusDto(String elevatorId, String operatingState, int currentFloor, String direction, String doorState, double currentWeightKg) {
        this.elevatorId = elevatorId;
        this.operatingState = operatingState;
        this.currentFloor = currentFloor;
        this.direction = direction;
        this.doorState = doorState;
        this.currentWeightKg = currentWeightKg;
    }

    public String getElevatorId() {
        return elevatorId;
    }
    public void setElevatorId(String elevatorId) {
        this.elevatorId = elevatorId;
    }

    public String getOperatingState() {
        return operatingState;
    }
    public void setOperatingState(String operatingState) {
        this.operatingState = operatingState;
    }

    public int getCurrentFloor() {
        return currentFloor;
    }
    public void setCurrentFloor(int currentFloor) {
        this.currentFloor = currentFloor;
    }

    public String getDirection() {
        return direction;
    }
    public void setDirection(String direction) {
        this.direction = direction;
    }

    public String getDoorState() {
        return doorState;
    }
    public void setDoorState(String doorState) {
        this.doorState = doorState;
    }

    public double getCurrentWeightKg() {
        return currentWeightKg;
    }
    public void setCurrentWeightKg(double currentWeightKg) {
        this.currentWeightKg = currentWeightKg;
    }


}
