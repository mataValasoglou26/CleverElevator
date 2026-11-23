package io.github.cleverelevator.elevator;

import io.github.cleverelevator.common.BuildingConfig;
import io.github.cleverelevator.common.ElevatorStatusDto;

import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

@Service
public class ElevatorRegistry {
    // Stores all elevators.
    private final Map<String, ElevatorStatusDto> elevators = new ConcurrentHashMap<>();

    public ElevatorRegistry(BuildingConfig config) { 
        int total = config.getTotalElevators();
        //A maximum of 20 elevators are allowed.
        if (total < 2 || total > 20) {
            throw new IllegalArgumentException("Invalid number of elevators");
        } 
        for (int i = 0; i < total; i++) {
            String id = String.valueOf((char) ('A' +i));

            //Set the initial state of each elevator.
            ElevatorStatusDto elevator = new ElevatorStatusDto(
                id,
                "NORMAL",
                0,
                "IDLE",
                "CLOSED",
                0.0,
                new ArrayList<>());
                elevators.put(id, elevator);
        }
    }

    // Find an elevator by its ID.
    public ElevatorStatusDto getElevator(String id) {
        ElevatorStatusDto elevator = elevators.get(id);

        if (elevator == null) {
            throw new IllegalArgumentException(
                    "Elevator not found: " + id);

        }
        return elevator;
    }

    // Return all elevators.
    public Map<String, ElevatorStatusDto> getAllElevators() {
        return java.util.Collections.unmodifiableMap(elevators);
    }
}
