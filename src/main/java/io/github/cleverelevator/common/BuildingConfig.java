package io.github.cleverelevator.common;

import io.github.cleverelevator.central.UserRequestDto;
import io.github.cleverelevator.elevator.ElevatorStatusDto;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BuildingConfig {
    private int totalFloors = 6;
    private int totalElevators = 2;
    private int startingFloor = 0;
    List<String> idElevators = new ArrayList<>();


    UserRequestDto userEntrance = new UserRequestDto();

    public int getTopFloor() {
        return this.startingFloor + this.totalFloors -1;
    }

    public int getTotalFloors() {
        return totalFloors;
    }

    public void setTotalFloors(int totalFloors) {
        this.totalFloors = totalFloors;
    }

    public int getTotalElevators() {
        return totalElevators;
    }

    public void setTotalElevators(int totalElevators) {
        this.totalElevators = totalElevators;
    }

    public int getStartingFloor() {
        return startingFloor;
    }

    public void setStartingFloor(int startingFloor) {
        this.startingFloor = startingFloor;
    }

    public boolean isFloorValid(int floor) {
        return floor >=0;
    }

    public boolean isFloorInRange(int floor) {
        return (floor >= this.startingFloor && floor <= getTopFloor());
    }

    public List<String> getIdElevators() {
        for (char i = 'A'; i <= 'Z'; i++ ) {
            idElevators.add(String.valueOf(i));
        }
        return idElevators;
    }
}
