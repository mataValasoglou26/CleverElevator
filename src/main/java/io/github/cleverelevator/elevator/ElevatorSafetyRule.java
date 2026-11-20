package io.github.cleverelevator.elevator;

import io.github.cleverelevator.common.ElevatorStatusDto;

/*This interface checks for elevator safety before it starts moving */
public interface ElevatorSafetyRule {
    void validate(ElevatorStatusDto elevator, int targetFloor);
    
}
