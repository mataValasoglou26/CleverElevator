package io.github.cleverelevator.common;

import io.github.cleverelevator.common.ElevatorStatusDto;

public class DoorTimeoutRule {
    private final int maxOpenTime = 30;

    // Checks if the doors have been open for too long.
    public boolean isTimeout(ElevatorStatusDto elevator, int openSeconds) {
        if ("OPEN".equals(elevator.getDoorState()) && openSeconds >= maxOpenTime) {
            return true;
        }
        return false;
    }

    // Displays a warning.
    public void checkDoorTime(ElevatorStatusDto elevator, int openSeconds) {
        if (isTimeout(elevator, openSeconds)) {
            System.out.println("Warning: Doors open for too long!");
        }
    }
}
