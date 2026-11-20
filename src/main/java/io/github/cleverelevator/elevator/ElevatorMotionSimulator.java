package io.github.cleverelevator.elevator;

import io.github.cleverelevator.common.ElevatorStatusDto;
import org.springframework.stereotype.Component;

/*This class executes the movement from a floor to another and updates the situation */
@Component 
public class ElevatorMotionSimulator {

    private final ElevatorDisplay display;
    private final ElevatorConfig config;

    public ElevatorMotionSimulator(ElevatorDisplay display, ElevatorConfig config) {
        this.display = display;
        this.config = config;
    }    

    public void moveSingleStep(ElevatorStatusDto elevator, String direction) throws InterruptedException {
        elevator.setDirection(direction);
        if(!"MOVING".equals(elevator.getOperatingState())) {
            elevator.setOperatingState("MOVING");
            display.printStatus(elevator);
        }

        Thread.sleep(config.getFloorTravelTimeMs());
        int step;
        if(direction.equals("UP")) {
            step = 1;
        } else {
            step = -1;
        }
        elevator.setCurrentFloor(elevator.getCurrentFloor() + step);
    }

    public void stop(ElevatorStatusDto elevator, String state) {
        elevator.setDirection("IDLE");
        elevator.setOperatingState(state);
        display.printStatus(elevator);
    }
}
