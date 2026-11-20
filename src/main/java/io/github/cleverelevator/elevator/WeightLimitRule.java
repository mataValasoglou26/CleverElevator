package io.github.cleverelevator.elevator;

import org.springframework.stereotype.Component;

import io.github.cleverelevator.common.ElevatorStatusDto;

/*This class ensures that the elevator does not exceed the max weight limit */
@Component 
public class WeightLimitRule implements ElevatorSafetyRule {
    private final double maxWeightKg;

    public WeightLimitRule() {
        this.maxWeightKg = 1000.0;
    }

    public WeightLimitRule(double maxWeightKg) {
        this.maxWeightKg = maxWeightKg;
    }

    @Override
    public void validate(ElevatorStatusDto elevator, int targetFloor) {
        if (elevator.getCurrentWeightKg() > maxWeightKg) {
            throw new IllegalStateException("Elevator cannot function due to overweight load:" + elevator.getCurrentWeightKg() + "kg (max:" + maxWeightKg + "kg)");
        }
    }
}
