package io.github.cleverelevator.elevator;

import io.github.cleverelevator.common.ElevatorStatusDto;

import org.springframework.stereotype.Service;

@Service
public class ElevatorArrivalService {
    private final ElevatorDoorController doorController;
    private final ElevatorStopManager stopManager;

    public ElevatorArrivalService(
            ElevatorDoorController doorController,
            ElevatorStopManager stopManager) {
        this.doorController = doorController;
        this.stopManager = stopManager;
    }

    // Handles the arrival at the target floor.
    public void handleArrival(ElevatorStatusDto elevator) {
        synchronized (elevator) {
            // The elevator stops.
            elevator.setDirection("IDLE");

            // Removes the destination from the list.
            stopManager.removeNextStop(elevator);

            // Activates the door controller.
            doorController.operateDoors(elevator);

            // TODO: Notify the Central Controller.

        }
    }
}
