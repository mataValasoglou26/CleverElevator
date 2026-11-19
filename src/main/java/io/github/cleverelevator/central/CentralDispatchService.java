package io.github.cleverelevator.central;

import io.github.cleverelevator.common.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

// Υπηρεσία κατανομής αιτημάτων του Κεντρικού Συστήματος.
// Επικυρώνει τα αιτήματα των επιβατών, αναθέτει την επιλογή στον αλγόριθμο και αποστέλλει την εντολή στάσης.
@Service
public class CentralDispatchService {
    private static final String NORMAL_STATE = "NORMAL";
    private static final String EMERGENCY_STOP_STATE = "EMERGENCY_STOP";

    private final BuildingConfig building;
    private final DispatchAlgorithm algorithm;
    private final ElevatorRestClient elevatorClient;

    // Constructor με έγχυση εξαρτήσεων για κανονική εκτέλεση και δοκιμές (tests).
    public CentralDispatchService(BuildingConfig building, DispatchAlgorithm algorithm, ElevatorRestClient elevatorClient) {
        this.building = building;
        this.algorithm = algorithm;
        this.elevatorClient = elevatorClient;
    }

    // Επεξεργάζεται το αίτημα επιβάτη, καλεί τον αλγόριθμο για την ανάθεση ανελκυστήρα και του στέλνει την εντολή κίνησης.
    public String assignElevator(UserRequestDto userRequest) {
        Objects.requireNonNull(userRequest, "User request cannot be null");

        // Έλεγχος εγκυρότητας των ορόφων προέλευσης και προορισμού.
        building.validateFloor(userRequest.getSourceFloor());
        building.validateFloor(userRequest.getDestinationFloor());

        if (userRequest.getSourceFloor() == userRequest.getDestinationFloor()) {
            throw new InvalidFloorException("Source and destination floor are the same: " + userRequest.getSourceFloor());
        }

        // TODO: Να προστεθεί συγχρονισμός (lock) κατά την ανάγνωση καταστάσεων και την αποστολή εντολών όταν ενσωματωθεί το ElevatorRegistry.
        // Φιλτράρισμα μόνο των ανελκυστήρων που βρίσκονται σε κανονική λειτουργία (NORMAL) διατηρώντας τη σειρά.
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

        // Κλήση του αλγορίθμου για την ανάθεση ανελκυστήρα και έλεγχος εγκυρότητας του αποτελέσματος.
        String selectedElevatorId = algorithm.selectElevator(availableElevators, userRequest);
        if (selectedElevatorId == null || !availableElevators.containsKey(selectedElevatorId)) {
            throw new IllegalStateException("Algorithm returned an invalid or unavailable elevator id: " + selectedElevatorId);
        }

        // Δημιουργία και αποστολή της εντολής στάσης στον επιλεγμένο ανελκυστήρα.
        StopCommandDto stopCommand = new StopCommandDto(userRequest.getSourceFloor(), userRequest.getDestinationFloor());
        elevatorClient.sendStopCommand(selectedElevatorId, stopCommand);

        return selectedElevatorId;
    }

    // TEMPORAL: Θα αντικατασταθεί από το ElevatorRegistry.
    // Δημιουργεί εικονικές καταστάσεις για όλους τους ανελκυστήρες του κτιρίου βάσει της διαμόρφωσης.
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
