package io.github.cleverelevator.common;

public class StopCommandDto {
    //This class has get and set methods for a new stop
    private int pickupFloor;
    private int dropoffFloor;
    public StopCommandDto() {}

    public StopCommandDto(int pickupFloor, int dropoffFloor) {
        this.pickupFloor = pickupFloor;
        this.dropoffFloor = dropoffFloor;
    }

    public int getPickupFloor() {
        return pickupFloor;
    }

    public void setPickupFloor(int pickupFloor) {
        this.pickupFloor = pickupFloor;
    }

    public int getDropoffFloor() {
        return dropoffFloor;
    }

    public void setDropoffFloor(int dropoffFloor) {
        this.dropoffFloor = dropoffFloor;
    }
}
