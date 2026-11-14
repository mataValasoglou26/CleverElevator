package io.github.cleverelevator.central;

import io.github.cleverelevator.common.BuildingConfig;

/**
 * Εσωτερικές ρυθμίσεις που αφορούν αποκλειστικά το Κεντρικό Σύστημα
 * (διεύθυνση δικτύου ανελκυστήρων, συχνότητα polling και timeouts).
 */
public class CentralConfig {

    private final BuildingConfig building;
    private final long requestTimeoutMs;
    private final long pollingIntervalMs;

    public CentralConfig(BuildingConfig building, long requestTimeoutMs, long pollingIntervalMs) {

        this.building = building;
        this.requestTimeoutMs = requestTimeoutMs;
        this.pollingIntervalMs = pollingIntervalMs;

        validateParameters();
    }

    private void validateParameters() {

        if (building == null) {
            throw new IllegalArgumentException("Building configuration cannot be null");
        }

        if (requestTimeoutMs <= 0) {
            throw new IllegalArgumentException("Request timeout must be greater than 0");
        }
    }

    public BuildingConfig getBuilding() {
        return building;
    }

    public long getRequestTimeoutMs() {
        return requestTimeoutMs;
    }
}

