package io.github.cleverelevator.elevator;

import io.github.cleverelevator.common.ElevatorStatusDto;

public class ElevatorWarningService {
    // Returns a warning based on the elevator state.
    public String getWarning(ElevatorStatusDto elevator) {
        String state = elevator.getOperatingState();
        if ("EMERGENCY_STOP".equals(state)) {
            return "Emergency stop activated!";
        } else if ("FIRE_ALARM".equals(state)) {
            return "Fire alarm activated!";
    } else if("OVERLOADED".equals(state)) {
        return "Maximum weight exceeded!";
    }else if("NORMAL".equals(state)) {
        return "Normal operation";
    }return "Unknown operating state";}
    

    // Checks if the elevator is in normal operation.
    public boolean hasWarning(ElevatorStatusDto elevator) {
        return !"NORMAL".equals(elevator.getOperatingState());
    }
}
