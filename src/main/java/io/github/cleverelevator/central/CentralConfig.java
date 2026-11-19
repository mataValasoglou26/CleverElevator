package io.github.cleverelevator.central;

import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Properties;

// Internal settings that apply exclusively to the Central System.
// Manages communication parameters and timeouts (requestTimeoutMs).
// TODO: Will be extended with poller settings (pollingIntervalMs, maxConsecutiveFailures, maxStatusAgeMs) once periodic elevator monitoring is implemented.
@Component
public class CentralConfig {
    private final int requestTimeoutMs;

    // Spring uses this (no-argument) constructor because the class has two constructors and neither has an annotation.
    // The parameterized constructor is intended for tests.
    // Loads the central system settings from the central.properties file.
    public CentralConfig() {
        Properties centralProperties = new Properties();
        try (var input = getClass().getClassLoader().getResourceAsStream("central.properties")) {
            if (input == null) {
                throw new RuntimeException("central.properties not found");
            }
            centralProperties.load(input);
            this.requestTimeoutMs = getRequiredIntProperty(centralProperties, "central.request-timeout-ms");
        } catch (IOException e) {
            throw new RuntimeException("Could not load central configuration", e);
        }

        validateParameters();
    }

    // TODO: The property reading method is duplicated in BuildingConfig and NetworkConfig and should be unified into a helper class.
    // Reads a required property from the file and converts it to an integer.
    private static int getRequiredIntProperty(Properties centralProperties, String keyName) {
        String value = centralProperties.getProperty(keyName);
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
    public CentralConfig(int requestTimeoutMs) {
        this.requestTimeoutMs = requestTimeoutMs;
        validateParameters();
    }

    // Validates that the request timeout is a positive number.
    private void validateParameters() {
        if (requestTimeoutMs <= 0) {
            throw new IllegalArgumentException("Request timeout must be greater than 0, received: " + requestTimeoutMs);
        }
    }

    public int getRequestTimeoutMs() {
        return requestTimeoutMs;
    }
}
