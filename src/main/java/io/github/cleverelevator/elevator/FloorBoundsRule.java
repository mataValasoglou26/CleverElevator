package io.github.cleverelevator.elevator;

import org.springframework.stereotype.Component;
import io.github.cleverelevator.common.BuildingConfig;
import io.github.cleverelevator.common.ElevatorStatusDto;

/*This method ensures the target floor is within the valid floors of the building */
@Component 
public class FloorBoundsRule implements ElevatorSafetyRule {

    private final BuildingConfig buildingConfig;

    public FloorBoundsRule(BuildingConfig buildingConfig) {
        this.buildingConfig = buildingConfig;
    }

    @Override
    public void validate(ElevatorStatusDto elevator, int targetFloor) {
        buildingConfig.validateFloor(targetFloor);
    }
}
