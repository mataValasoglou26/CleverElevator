package io.github.cleverelevator.evaluation.model;

public class Metrics {
    private int totalPassengersServed = 0;
    private double averageWaitTimeSeconds = 0.0;
    private double averageJourneyTimeSeconds = 0.0;
    private double maxWaitTimeSeconds = 0.0;
    private int overloadedRejections = 0;
    private int totalRequests = 0;

    public int getTotalPassengersServed() { return totalPassengersServed; }
    public void setTotalPassengersServed(int totalPassengersServed) { this.totalPassengersServed = totalPassengersServed; }

    public double getAverageWaitTimeSeconds() { return averageWaitTimeSeconds; }
    public void setAverageWaitTimeSeconds(double averageWaitTimeSeconds) { this.averageWaitTimeSeconds = averageWaitTimeSeconds; }

    public double getAverageJourneyTimeSeconds() { return averageJourneyTimeSeconds; }
    public void setAverageJourneyTimeSeconds(double averageJourneyTimeSeconds) { this.averageJourneyTimeSeconds = averageJourneyTimeSeconds; }

    public double getMaxWaitTimeSeconds() { return maxWaitTimeSeconds; }
    public void setMaxWaitTimeSeconds(double maxWaitTimeSeconds) { this.maxWaitTimeSeconds = maxWaitTimeSeconds; }

    public int getOverloadedRejections() { return overloadedRejections; }
    public void setOverloadedRejections(int overloadedRejections) { this.overloadedRejections = overloadedRejections; }

    public int getTotalRequests() { return totalRequests; }
    public void setTotalRequests(int totalRequests) { this.totalRequests = totalRequests; }
}
