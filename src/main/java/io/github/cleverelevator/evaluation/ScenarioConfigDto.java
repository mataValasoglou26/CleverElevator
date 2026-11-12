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
        return totalElevators;
    }

    public String getPassengerTrafficScenario() {
        return passengerTrafficScenario;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setTotalElevators(int totalElevators) {
        this.totalFloors = totalElevators;
    }

    public void setTotalFloors(int totalElevators) {
        this.totalFloors = totalElevators;
    }

    public void setPassengerTrafficScenario(String passengerTrafficScenario) {
        this.passengerTrafficScenario = passengerTrafficScenario;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

}
