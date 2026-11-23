package io.github.cleverelevator.elevator;

import io.github.cleverelevator.common.ElevatorStatusDto;
import org.springframework.stereotype.Service;

@Service
public class ElevatorStateManager {

    // Update the operating state of the elevator.
    public void updateState(
        ElevatorStatusDto elevator,String state) {

            //Check if the operating state is valid.
            if (!"NORMAL".equals(state)
                && !"EMERGENCY_STOP".equals(state)
                && ! "FIRE_ALARM".equals(state)
                && ! "OVERLOADED".equals(state)) {
                    throw new IllegalArgumentException(
                        "Invalid operating state: " + state);
                }
                synchronized (elevator) {
                    elevator.setOperatingState(state);

                    //Stop the elevator's movement if the operating state is not NORMAL.
                    if (!"NORMAL".equals(state)) {
                        elevator.setDirection("IDLE");
                    }
                }
        }

    // Check if the elevator is allowed to move.
    public boolean canMove(ElevatorStatusDto elevator) {
        synchronized (elevator) {
            return "NORMAL".equals(elevator.getOperatingState())
                    && "CLOSED".equals(elevator.getDoorState());
        }
    }
}