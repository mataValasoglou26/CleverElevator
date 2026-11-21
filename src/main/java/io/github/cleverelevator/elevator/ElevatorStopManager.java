package io.github.cleverelevator.elevator;

import io.github.cleverelevator.common.BuildingConfig;
import io.github.cleverelevator.common.ElevatorStatusDto;

import org.springframework.stereotype.Service;

@Service 
public class ElevatorStopManager {
    private final BuildingConfig config;

    public ElevatorStopManager(BuildingConfig config) {
        this.config = config;
    }

    //Add a new destination.
    public void addStop(ElevatorStatusDto elevator, int floor) {
        config.validateFloor(floor);
        synchronized (elevator) {

            //Don't add the same stop twice.
            if (!elevator.getNextStops().contains(floor)) {
                elevator.getNextStops().add(floor);
            }
    
        }
    }

    //Check if there are any stops.
    public boolean hasStops(ElevatorStatusDto elevator) {
        synchronized (elevator) {
            return !elevator.getNextStops().isEmpty();
        }
    }
    //Get the next destination.
    public int getNextStop(ElevatorStatusDto elevator) {
        synchronized (elevator) {
            if (elevator.getNextStops().isEmpty()) {
                throw new IllegalStateException("No stops available");
            }
            return elevator.getNextStops().get(0);
        }
    }
    //Remove the stop after arrival.
    public void removeNextStop(ElevatorStatusDto elevator) {
        synchronized (elevator) {
            if (!elevator.getNextStops().isEmpty()) {
                elevator.getNextStops().remove(0);
            }
        }
    }
}