package io.github.cleverelevator.elevator;

import io.github.cleverelevator.common.ElevatorStatusDto;
import org.springframework.stereotype.Component;

/*This method ensures the elevator doors are closed before it starts moving */
@Component 
public class DoorClosedRule implements ElevatorSafetyRule {

    @Override
    public void validate(ElevatorStatusDto elevator, int targetFloor) {
        if (!"CLOSED".equals(elevator.getDoorState())) {
            throw new IllegalStateException("Error.Doors are closed");
        }
    }
     
}
