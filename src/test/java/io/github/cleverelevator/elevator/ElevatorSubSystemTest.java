package io.github.cleverelevator.elevator;

import io.github.cleverelevator.common.BuildingConfig;
import io.github.cleverelevator.common.ElevatorStatusDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;


public class ElevatorSubSystemTest {

    private ElevatorMotorController motorController;
    private ElevatorDoorController doorController;
    private ElevatorStatusDto elevator;

    //This method sets up a fresh elevator at thr ground floor(0) with closed doors each test
    @BeforeEach 
    void setUp() {
        BuildingConfig buildingConfig = new BuildingConfig(10, 2);
        ElevatorConfig elevatorConfig = new ElevatorConfig();
        ElevatorDisplay elevatorDisplay = new ElevatorDisplay();

        ElevatorSafetyValidator safetyValidator = new ElevatorSafetyValidator(buildingConfig);
        ElevatorMotionSimulator motionSimulator = new ElevatorMotionSimulator(elevatorDisplay, elevatorConfig);

        motorController = new ElevatorMotorController(safetyValidator , motionSimulator, elevatorDisplay);
        doorController = new ElevatorDoorController(elevatorDisplay, elevatorConfig);
        elevator = new ElevatorStatusDto();
        //we are going to test the first elevator(A)
        elevator.setElevatorId("A");
        elevator.setCurrentFloor(0);
        elevator.setDoorState("CLOSED");
        elevator.setDirection("IDLE");
        elevator.setOperatingState("NORMAL");
    }

    //this method tests the movement from floor 0 to floor 3 and if the doors are operating properly
    @Test 
    void testMoveToFloorAndOperateDoors() {
        motorController.moveToFloor(elevator, 3);
        doorController.operateDoors(elevator);

        assertEquals(3, elevator.getCurrentFloor());
        assertEquals("NORMAL", elevator.getOperatingState());
        assertEquals("CLOSED", elevator.getDoorState());
    }

    //This method tests that the safety validator blocks movement when the doors are open
    @Test 
    void testCannotMoveWhenDoorsAreOpen() {
        elevator.setDoorState("OPEN");

    try {
        motorController.moveToFloor(elevator, 2);
        fail("Doors are open");
        } catch (IllegalStateException e) {
        //the elevator blocked movement!!
        }

    }

    //This method tests the movement from floor 3 to floor 0
    @Test
    void testMoveDownToGroundFloor() {
        elevator.setCurrentFloor(3);

        motorController.moveToFloor(elevator, 0);
        doorController.operateDoors(elevator);

        assertEquals(0, elevator.getCurrentFloor());
        assertEquals("NORMAL", elevator.getOperatingState());
        assertEquals("CLOSED", elevator.getDoorState());
    }
}
