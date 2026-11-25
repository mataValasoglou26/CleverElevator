package io.github.cleverelevator.elevator;

import org.springframework.stereotype.Component;

import io.github.cleverelevator.common.ElevatorStatusDto;

@Component 
public class ElevatorEmergencyController {
    public void emergencyStop(ElevatorStatusDto elevator) {
        if (elevator == null) {
            throw new IllegalArgumentException("Elevator cannot be null");
        }
        synchronized (elevator) {
            elevator.setOperatingState("EMERGENCY STOP");
            elevator.setDirection("IDLE");
            if (elevator.getNextStops() != null) {
                elevator.getNextStops().clear();
            }
        }
        System.out.println("[EMERGENCY] Elevator " + elevator.getElevatorId() 
    + "stopped immediately at floor " + elevator.getCurrentFloor()
    + ".Pending stops cleared.");
    }
}
