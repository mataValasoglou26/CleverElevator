package io.github.cleverelevator.evaluation.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class ScenarioRequest {

    @Min(2) @Max(20)
    private int totalElevators;

    @Min(3) @Max(200)
    private int totalFloors;

    @NotNull
    private TrafficScenario passengerTrafficScenario;

    @Min(1) @Max(120)
    private int durationMinutes;

    private String centralSystemBaseUrl = "http://localhost:8000";

    public int getTotalElevators() { return totalElevators; }
    public void setTotalElevators(int totalElevators) { this.totalElevators = totalElevators; }

    public int getTotalFloors() { return totalFloors; }
    public void setTotalFloors(int totalFloors) { this.totalFloors = totalFloors; }

    public TrafficScenario getPassengerTrafficScenario() { return passengerTrafficScenario; }
    public void setPassengerTrafficScenario(TrafficScenario passengerTrafficScenario) { this.passengerTrafficScenario = passengerTrafficScenario; }

    public int getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(int durationMinutes) { this.durationMinutes = durationMinutes; }

    public String getCentralSystemBaseUrl() { return centralSystemBaseUrl; }
    public void setCentralSystemBaseUrl(String centralSystemBaseUrl) { this.centralSystemBaseUrl = centralSystemBaseUrl; }
}
