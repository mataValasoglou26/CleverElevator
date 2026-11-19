package io.github.cleverelevator.common;

import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

// Building configuration class shared across all subsystems.
// Defines the number of floors, elevators, and valid floor boundaries.
@Component
public class BuildingConfig {
    private final int totalFloors;
    private final int totalElevators;

    // Spring uses this (no-argument) constructor because the class has two constructors and neither has an annotation.
    // The parameterized constructor is intended for tests.
    // Loads the building settings from the building.properties file.
    public BuildingConfig() {
        Properties buildingProperties = new Properties();
        try (var input = getClass().getClassLoader().getResourceAsStream("building.properties")) {
            if (input == null) {
                throw new RuntimeException("building.properties not found");
            }
            buildingProperties.load(input);
            this.totalFloors = getRequiredIntProperty(buildingProperties, "building.total-floors");
            this.totalElevators = getRequiredIntProperty(buildingProperties, "building.total-elevators");
        } catch (IOException e) {
            throw new RuntimeException("Could not load building configuration", e);
        }

        validateParameters();
    }

    // Reads a required property from the file and converts it to an integer.
    private int getRequiredIntProperty(Properties buildingProperties, String keyName) {
        String value = buildingProperties.getProperty(keyName);
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Property '" + keyName + "' cannot be null or empty");
        }

        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Property '" + keyName + "' must be a valid integer, but got: '" + value + "'", e);
        }
    }

    // Alternative constructor for manually setting parameters (e.g., in tests).
    public BuildingConfig(int totalFloors, int totalElevators) {
        this.totalFloors = totalFloors;
        this.totalElevators = totalElevators;
        validateParameters();
    }

    // Validates that the floors and elevators are within the allowed limits.
    private void validateParameters() {
        if (totalFloors < 3 || totalFloors > 200) {
            throw new IllegalArgumentException("Total floors must be between 3 and 200, received " + totalFloors);
        }
        if (totalElevators < 2 || totalElevators > 20) {
            throw new IllegalArgumentException("Total elevators must be between 2 and 20, received " + totalElevators);
        }
    }

    // Checks if a floor is valid (not a basement and not above the top floor).
    public void validateFloor(int floor) {
        if (floor < 0  ) {
            throw new InvalidFloorException("This building does not have a basement");
        }
        if (floor > getTopFloor()) {
            throw new InvalidFloorException("This floor: " + floor + " exceeds the top floor");
        }
    }

    // Generates the list of elevator IDs in alphabetical order ("A", "B", "C", ...).
    public List<String> getElevatorIds() {
        List<String> elevatorsIds = new ArrayList<>();
        for (int i = 0; i < this.totalElevators; i++) {
            elevatorsIds.add(String.valueOf((char) ('A' + i)));
        }
        return elevatorsIds;
    }

    // Calculates and returns the highest floor of the building (0-indexed).
    public int getTopFloor() {
        return this.totalFloors - 1;
    }

    public int getTotalFloors() {
        return totalFloors;
    }

    public int getTotalElevators() {
        return totalElevators;
    }
}
