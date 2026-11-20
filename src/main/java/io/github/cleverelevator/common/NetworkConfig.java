package io.github.cleverelevator.common;

import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Properties;

// Network configuration class shared across all subsystems.
// Defines the host, communication ports, and builds base URLs.
@Component
public class NetworkConfig {
    private static final int MAX_ELEVATORS = 20;
    private static final int MAX_ELEVATOR_INDEX = MAX_ELEVATORS - 1;

    private final String host;
    private final int centralPort;
    private final int evaluationPort;
    private final int elevatorBasePort;

    // Spring uses this (no-argument) constructor because the class has two constructors and neither has an annotation.
    // The parameterized constructor is intended for tests.
    // Loads the network settings from the building.properties file.
    public NetworkConfig() {
        Properties networkProperties = new Properties();
        try (var input = getClass().getClassLoader().getResourceAsStream("building.properties")) {
            if (input == null) {
                throw new RuntimeException("building.properties not found");
            }
            networkProperties.load(input);
            this.host = getRequiredStringProperty(networkProperties, "network.host");
            this.centralPort = getRequiredIntProperty(networkProperties, "network.central-port");
            this.evaluationPort = getRequiredIntProperty(networkProperties, "network.evaluation-port");
            this.elevatorBasePort = getRequiredIntProperty(networkProperties, "network.elevator-base-port");
        } catch (IOException e) {
            throw new RuntimeException("Could not load network configuration", e);
        }

        validateParameters();
    }
    // TODO: The two methods below are duplicated in BuildingConfig and should be unified into a helper class.
    // Reads a required property from the file and converts it to an integer.
    private static int getRequiredIntProperty(Properties networkProperties, String keyName) {
        String value = getRequiredStringProperty(networkProperties, keyName);
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Property '" + keyName + "' must be a valid integer, but got: '" + value + "'", e);
        }
    }

    // Reads a required property from the file and converts it to a String.
    private static String getRequiredStringProperty(Properties networkProperties, String keyName) {
        String value = networkProperties.getProperty(keyName);
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Property '" + keyName + "' cannot be null or empty");
        }
        return value.trim();
    }

    // Alternative constructor for manually setting network parameters (e.g., in tests).
    public NetworkConfig(String host, int centralPort, int evaluationPort, int elevatorBasePort) {
        this.host = host;
        this.centralPort = centralPort;
        this.evaluationPort = evaluationPort;
        this.elevatorBasePort = elevatorBasePort;
        validateParameters();
    }

    // Validates that the host is not blank and that ports are within allowed ranges without overlaps.
    private void validateParameters() {
        if (host == null || host.isBlank()) {
            throw new IllegalArgumentException("host cannot be null or blank");
        }
        validatePort("central", centralPort);
        validatePort("evaluation", evaluationPort);
        validatePort("elevator base", elevatorBasePort);
        int lastElevatorPort = elevatorBasePort + MAX_ELEVATOR_INDEX;

        if (lastElevatorPort > 65535) {
            throw new IllegalArgumentException("Elevator port " + MAX_ELEVATORS + " (" + lastElevatorPort + ") is out of range for base port " + elevatorBasePort);
        }
        if (centralPort == evaluationPort) {
            throw new IllegalArgumentException("central port and evaluation port cannot be equal, received: " + centralPort + ", " + evaluationPort);
        }
        validateNoElevatorPortOverlap("central", centralPort, lastElevatorPort);
        validateNoElevatorPortOverlap("evaluation", evaluationPort, lastElevatorPort);
    }

    // Verifies that a port belongs to the valid range of non-reserved ports (1024 - 65535).
    public void validatePort(String name, int port) {
        if (port < 1024 || port > 65535) {
            throw new IllegalArgumentException(name + " port must be between 1024 and 65535, received port is " + port);
        }
    }

    // Checks that a port does not overlap with the port range reserved for elevators.
    public void validateNoElevatorPortOverlap(String name, int port, int lastElevatorPort) {
        if (port >= elevatorBasePort && port <= lastElevatorPort) {
            throw new IllegalArgumentException(name + " port cannot be within the elevator port range (" + elevatorBasePort + " to " + lastElevatorPort + ") received port is " + port);
        }
    }

    public String getHost() {
        return host;
    }

    public int getCentralPort() {
        return centralPort;
    }

    public int getEvaluationPort() {
        return evaluationPort;
    }

    // Calculates an elevator's port based on its letter identifier ("A" to "T").
    public int getElevatorPort(String elevatorId) {
        if (elevatorId == null || elevatorId.isBlank()) {
            throw new IllegalArgumentException("elevator id cannot be null or blank, received: " + elevatorId);
        }
        if (elevatorId.length() > 1) {
            throw new IllegalArgumentException("elevator id must not exceed 1 character, received: " + elevatorId);
        }
        char id = elevatorId.charAt(0);
        char lastElevatorId = (char) ('A' + MAX_ELEVATOR_INDEX);
        if (id < 'A' || id > lastElevatorId) {
            throw new IllegalArgumentException("elevator id must be between A and " + lastElevatorId + ", received: " + elevatorId);
        }
        return elevatorBasePort + id - 'A';
    }

    // Builds the base URL by combining the host and the given port.
    private String buildUrl(int port) {
        return "http://" + host + ":" + port;
    }

    // Returns the base URL of the central control system.
    public String getCentralUrl() {
        return buildUrl(centralPort);
    }

    // Returns the base URL of the evaluation system.
    public String getEvaluationUrl() {
        return buildUrl(evaluationPort);
    }

    // Returns the base URL of a specific elevator based on its ID.
    public String getElevatorUrl(String elevatorId) {
        return buildUrl(getElevatorPort(elevatorId));
    }
}
