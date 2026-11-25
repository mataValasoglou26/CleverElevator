package io.github.cleverelevator.elevator;

import io.github.cleverelevator.common.ElevatorStatusDto;
import org.springframework.stereotype.Component;

@Component 
public class EmergencyStateRule implements ElevatorSafetyRule { 

    @Override 
    public void validate(ElevatorStatusDto elevator, int targetFloor) {
        if (elevator == null) {
            throw new IllegalStateException("Elevator status cannot be null");
        }
        String state = elevator.getOperatingState();
        if ("EMERGENCY_STOP".equals(state) || "FIRE_ALARM".equals(state)) {
            throw new IllegalStateException("Cannot move elevator||Emergency");
        }
    }
    
}
