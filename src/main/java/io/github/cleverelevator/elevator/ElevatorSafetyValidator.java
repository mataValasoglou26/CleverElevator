package io.github.cleverelevator.elevator;

import io.github.cleverelevator.common.BuildingConfig;
import io.github.cleverelevator.common.ElevatorStatusDto;
import org.springframework.stereotype.Component;

/*This class checks if the elevator can start/function */
@Component 
public class ElevatorSafetyValidator {

    private final BuildingConfig buildingConfig;

    public ElevatorSafetyValidator(BuildingConfig buildingConfig) {
        this.buildingConfig = buildingConfig;
    }

    public void validateCanMove(ElevatorStatusDto elevator, int targetFloor) {
        //checking if the floor is valid
        buildingConfig.validateFloor(targetFloor);

       //checking if the doors are closed
        if(!"CLOSED".equals(elevator.getDoorState())) {
            throw new IllegalStateException("Cannot move elevator when the doors are " + elevator.getDoorState());
        }    
    }
}
