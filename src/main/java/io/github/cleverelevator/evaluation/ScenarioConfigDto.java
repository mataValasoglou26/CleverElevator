package io.github.cleverelevator.evaluation;

public class ScenarioConfigDto {
    //This method is for tests
    //The following variables are aligned with JSON

    private int totalElevators;
    private int totalFloors;
    private String passengerTrafficScenario;
    private int durationMinutes;

    public ScenarioConfigDto() {}

    public int getTotalElevators() {
        return totalElevators;
    }

    public int getTotalFloors() {
        return totalFloors;
    }

    public String getPassengerTrafficScenario() {
        return passengerTrafficScenario;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setTotalElevators(int totalElevators) {
        this.totalElevators = totalElevators;
    }

    public void setTotalFloors(int totalFloors) {
        this.totalFloors = totalFloors;
    }

    public void setPassengerTrafficScenario(String passengerTrafficScenario) {
        this.passengerTrafficScenario = passengerTrafficScenario;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

}
