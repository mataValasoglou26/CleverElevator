package io.github.cleverelevator.common;

import io.github.cleverelevator.common.ElevatorStatusDto;

public class EmergencyReturnService {
    private final int groundFloor = 0;

    // Checks if emergency return is required.
    public boolean requiresReturn(ElevatorStatusDto elevator) {
        return "FIRE_ALARM".equals(
                elevator.getOperatingState());
    }

    // Prepares the return to the ground floor.
    public void prepareReturn(ElevatorStatusDto elevator) {
        synchronized (elevator) {
            if (!requiresReturn(elevator)) {
                return;
            }
            elevator.setDirection("IDLE");
            elevator.getNextStops().clear();
            if (elevator.getCurrentFloor() != groundFloor) {
                elevator.getNextStops().add(groundFloor);
            }
        }
    }

    // Checks if the elevator has reached the ground floor.
    public boolean hasReachedGround(ElevatorStatusDto elevator) {
        return elevator.getCurrentFloor() == groundFloor;
    }
}