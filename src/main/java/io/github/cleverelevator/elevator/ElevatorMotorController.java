package io.github.cleverelevator.elevator;

import io.github.cleverelevator.common.ElevatorStatusDto;
import org.springframework.stereotype.Component;

/*Coordinates safety validation and elevator movement step by step */
@Component 
public class ElevatorMotorController {

    private final ElevatorSafetyValidator safetyValidator;
    private final ElevatorMotionSimulator motionSimulator;
    private final ElevatorDisplay display;

    public ElevatorMotorController(ElevatorSafetyValidator safetyValidator,ElevatorMotionSimulator motionSimulator, ElevatorDisplay display) {
        this.safetyValidator = safetyValidator;
        this.motionSimulator = motionSimulator;
        this.display = display;
    }

    //This method moves the elevator till it reaches the target floor
    public void moveToFloor(ElevatorStatusDto elevator, int targetFloor) {
        safetyValidator.validateCanMove(elevator, targetFloor);

        if (elevator.getCurrentFloor() == targetFloor) {
            motionSimulator.stop (elevator, "NORMAL");
            return;
        }

        while (elevator.getCurrentFloor() != targetFloor) {
            moveOneFloor(elevator, targetFloor);
        }
    }

    public void moveOneFloor(ElevatorStatusDto elevator, int targetFloor) {
        safetyValidator.validateCanMove(elevator, targetFloor);

        if (elevator.getCurrentFloor() == targetFloor){
            motionSimulator.stop(elevator, "NORMAL");
            return;
        }

        try{
            String direction;
            if (elevator.getCurrentFloor() < targetFloor) {
                direction = "UP";
            } else {
                direction = "DOWN";
            }

            motionSimulator.moveSingleStep(elevator, direction);

            if (elevator.getCurrentFloor() == targetFloor) {
                motionSimulator.stop(elevator, "NORMAL");
            } else {
                display.printStatus(elevator);
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            motionSimulator.stop(elevator, "EMERGENCY_STOP");
            System.out.println("Technical issue");
        }
    }
    
}
