package io.github.cleverelevator.central;

public class UserRequestDto {

    //This class helps transfer data from user to CentralController
    private int sourceFloor;
    private int destinationFloor;

    public UserRequestDto() {}

    public int getSourceFloor() {
        return sourceFloor;
    }

    public void setSourceFloor(int sourceFloor){
        this.sourceFloor = sourceFloor;
    }

    public int getDestinationFloor() {
        return destinationFloor;
    }

    public void setDestinationFloor(int destinationFloor) {
        this.destinationFloor = destinationFloor;
    }
}
