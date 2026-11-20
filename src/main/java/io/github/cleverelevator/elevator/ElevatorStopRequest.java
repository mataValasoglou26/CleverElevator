package io.github.cleverelevator.elevator;

//Elevator stop request
public class ElevatorStopRequest {
    //Requested floor
    private int floor;
    //Default constructor
    public ElevatorStopRequest() {
    }
    //Constructor with floor parameter
    public ElevatorStopRequest(int floor) {
        this.floor = floor;
    }
    //Getter and setter for floor
    public int getFloor() {
        return floor;
    }

    public void setFloor(int floor) {
        this.floor = floor;
    }
}
