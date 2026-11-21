package io.github.cleverelevator.elevator;

import io.github.cleverelevator.common.ElevatorStatusDto;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class ElevatorEngine {

    private final ElevatorRegistry registry;
    private final ElevatorStopManager stopManager;
    private final ElevatorStateManager stateManager;
    private final ElevatorMotorController motorController;
    private final ElevatorArrivalService arrivalService;

    public ElevatorEngine(
            ElevatorRegistry registry,
            ElevatorStopManager stopManager,
            ElevatorStateManager stateManager,
            ElevatorMotorController motorController,
            ElevatorArrivalService arrivalService) {

        this.registry = registry;
        this.stopManager = stopManager;
        this.stateManager = stateManager;
        this.motorController = motorController;
        this.arrivalService = arrivalService;
    }

    // Adds a new stop.
    public void addStop(String elevatorId, int floor) {
        ElevatorStatusDto elevator = registry.getElevator(elevatorId);
        stopManager.addStop(elevator, floor);
    }

    // Returns the current elevator status.
    public ElevatorStatusDto getElevatorStatus(String elevatorId) {
        return registry.getElevator(elevatorId);
    }

    // Updates the operating state.
    public void updateOperatingState(
            String elevatorId, String state) {
        ElevatorStatusDto elevator = registry.getElevator(elevatorId);
        stateManager.updateState(elevator, state);
    }

    // Checks the elevators every 500 ms.
    @Scheduled(fixedDelay = 500)
    public void runStep() {
        for (ElevatorStatusDto elevator : registry.getAllElevators().values()) {
            synchronized (elevator) {

                // Checks if the elevator can move.
                if (!stateManager.canMove(elevator)) {
                    continue;
                }

                // Checks if there are any stops.
                if (!stopManager.hasStops(elevator)) {
                    elevator.setDirection("IDLE");
                    continue;
                }

                // Finds the next destination.
                int target = stopManager.getNextStop(elevator);

                if (elevator.getCurrentFloor() != target) {

                    motorController.moveOneFloor(elevator, target);
                } else {
                    arrivalService.handleArrival(elevator);

                }
            }
        }
    }
}
