package io.github.cleverelevator.elevator;

import io.github.cleverelevator.common.BuildingConfig;
import io.github.cleverelevator.common.ElevatorStatusDto;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

/*This class checks if the elevator can start/function */
@Component 
public class ElevatorSafetyValidator {

    private final List<ElevatorSafetyRule> rules;

    @Autowired
    public ElevatorSafetyValidator(List<ElevatorSafetyRule> rules) {
        this.rules = rules;
    }

    public ElevatorSafetyValidator(BuildingConfig buildingConfig) {
        this.rules = List.of(new DoorClosedRule(), new FloorBoundsRule(buildingConfig), new WeightLimitRule(1000.0));
    }

    public void validateCanMove(ElevatorStatusDto elevator, int targetFloor) {
        for (ElevatorSafetyRule rule : rules) {
            rule.validate(elevator, targetFloor);
        }
    }
}
