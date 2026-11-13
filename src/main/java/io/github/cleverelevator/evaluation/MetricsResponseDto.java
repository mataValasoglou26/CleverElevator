package io.github.cleverelevator.evaluation;

public class MetricsResponseDto {

    private String scenarioId;
    private String status;
    private int totalPassengersServed;
    private double averageWaitTimeSeconds;
    private double averageJourneyTimeSeconds;

    public MetricsResponseDto() {}

    public MetricsResponseDto(String scenarioId, String status, int totalPassengersServed, double averageWaitTimeSeconds, double averageJourneyTimeSeconds) {
        this.scenarioId = scenarioId;
        this.status = status;
        this.totalPassengersServed = totalPassengersServed;
        this.averageWaitTimeSeconds = averageWaitTimeSeconds;
        this.averageJourneyTimeSeconds = averageJourneyTimeSeconds;
    }

    public String getScenarioId() {
        return scenarioId;
    }
    public void setScenarioId(String scenarioId) {
        this.scenarioId = scenarioId;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public int getTotalPassengersServed() {
        return totalPassengersServed;
    }
    public void setTotalPassengersServed(int totalPassengersServed) {
        this.totalPassengersServed = totalPassengersServed;
    }

    public double getAverageWaitTimeSeconds() {
        return averageWaitTimeSeconds;
    }
    public void setAverageWaitTimeSeconds(double averageWaitTimeSeconds) {
        this.averageWaitTimeSeconds = averageWaitTimeSeconds;
    }

    public double getAverageJourneyTimeSeconds() {
        return averageJourneyTimeSeconds;
    }
    public void setAverageJourneyTimeSeconds(double averageJourneyTimeSeconds) {
        this.averageJourneyTimeSeconds = averageJourneyTimeSeconds;
    }
}


}
