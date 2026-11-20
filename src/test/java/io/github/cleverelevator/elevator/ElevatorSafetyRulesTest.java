package io.github.cleverelevator.elevator;

import io.github.cleverelevator.common.BuildingConfig;
import io.github.cleverelevator.common.ElevatorStatusDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.fail;

public class ElevatorSafetyRulesTest {
    private ElevatorStatusDto elevator;
    private ElevatorSafetyValidator safetyValidator;

    @BeforeEach
    void setUp() {
        BuildingConfig buildingConfig = new BuildingConfig();
        safetyValidator = new ElevatorSafetyValidator(buildingConfig);
        elevator = new ElevatorStatusDto("A", "IDLE", 0, "IDLE", "CLOSED", 0.0, new ArrayList<>());
    }

    //Tests that the doors are closed, floor is valid and the weight is within limit
    @Test
    void testValidMovementPassesAllRules() {
        elevator.setCurrentWeightKg(500.0);
        safetyValidator.validateCanMove(elevator, 3);
    }

    //Tests that the movement is blocked above max weight
    @Test
    void testCannotMoveWhenOverweight() {
        elevator.setCurrentWeightKg(1200.0);

        try {
            safetyValidator.validateCanMove(elevator, 2);
            fail("overweight load: the elevator cannot move");
        } catch (IllegalStateException e) {
            //blocked the movement
        }
    }
}
