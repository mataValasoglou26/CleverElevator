package io.github.cleverelevator.central;

import io.github.cleverelevator.common.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

// Dispatch service of the Central System.
// Validates passenger requests, delegates selection to the algorithm, and sends the stop command.
@Service
public class CentralDispatchService {
    private static final String NORMAL_STATE = "NORMAL";
    private static final String EMERGENCY_STOP_STATE = "EMERGENCY_STOP";

    private final BuildingConfig building;
    private final DispatchAlgorithm algorithm;
    private final ElevatorRestClient elevatorClient;

    // Constructor with dependency injection for normal execution and tests.
    public CentralDispatchService(BuildingConfig building, DispatchAlgorithm algorithm, ElevatorRestClient elevatorClient) {
        this.building = building;
        this.algorithm = algorithm;
        this.elevatorClient = elevatorClient;
    }

    // Processes the passenger request, calls the algorithm to assign an elevator, and sends it the movement command.
    public String assignElevator(UserRequestDto userRequest) {
        Objects.requireNonNull(userRequest, "User request cannot be null");

        // Validate source and destination floors.
        building.validateFloor(userRequest.getSourceFloor());
        building.validateFloor(userRequest.getDestinationFloor());

        if (userRequest.getSourceFloor() == userRequest.getDestinationFloor()) {
            throw new InvalidFloorException("Source and destination floor are the same: " + userRequest.getSourceFloor());
        }

        // TODO: Add synchronization (lock) when reading statuses and sending commands once ElevatorRegistry is integrated.
        // Filter only elevators in normal operation (NORMAL) while preserving order.
        Map<String, ElevatorStatusDto> availableElevators = getMockStatusMap().entrySet().stream()
                .filter(entry -> NORMAL_STATE.equals(entry.getValue().getOperatingState()))
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (existing, replacement) -> existing,
                        LinkedHashMap::new
                ));

        if (availableElevators.isEmpty()) {
            throw new NoElevatorAvailableException("No available elevators in NORMAL state for source floor " + userRequest.getSourceFloor());
        }

        // Call the algorithm to assign an elevator and validate the result.
        String selectedElevatorId = algorithm.selectElevator(availableElevators, userRequest);
        if (selectedElevatorId == null || !availableElevators.containsKey(selectedElevatorId)) {
            throw new IllegalStateException("Algorithm returned an invalid or unavailable elevator id: " + selectedElevatorId);
        }

        // Create and send the stop command to the selected elevator.
        StopCommandDto stopCommand = new StopCommandDto(userRequest.getSourceFloor(), userRequest.getDestinationFloor());
        elevatorClient.sendStopCommand(selectedElevatorId, stopCommand);

        return selectedElevatorId;
    }

    // TEMPORARY: Will be replaced by ElevatorRegistry.
    // Generates mock statuses for all building elevators based on configuration.
    private Map<String, ElevatorStatusDto> getMockStatusMap() {
        Map<String, ElevatorStatusDto> mockElevatorStatus = new LinkedHashMap<>();
        List<String> elevatorIds = building.getElevatorIds();

        for (int i = 0; i < elevatorIds.size(); i++) {
            String elevatorId = elevatorIds.get(i);
            int currentFloor = i % building.getTotalFloors();
            String operatingState = (i % 3 == 2) ? EMERGENCY_STOP_STATE : NORMAL_STATE;

            mockElevatorStatus.put(elevatorId, new ElevatorStatusDto(
                    elevatorId,
                    operatingState,
                    currentFloor,
                    "IDLE",
                    "CLOSED",
                    0.0,
                    new ArrayList<>()
            ));
        }

        return mockElevatorStatus;
    }
}
