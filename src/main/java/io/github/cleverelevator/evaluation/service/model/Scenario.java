package io.github.cleverelevator.evaluation.model;

import java.time.Instant;

public class Scenario {
    private String scenarioId;
    private ScenarioStatus status;
    private ScenarioRequest config;
    private Instant startedAt;
    private Instant completedAt;
    private Metrics metrics = new Metrics();
    private String message = "";

    public String getScenarioId() { return scenarioId; }
    public void setScenarioId(String scenarioId) { this.scenarioId = scenarioId; }

    public ScenarioStatus getStatus() { return status; }
    public void setStatus(ScenarioStatus status) { this.status = status; }

    public ScenarioRequest getConfig() { return config; }
    public void setConfig(ScenarioRequest config) { this.config = config; }

    public Instant getStartedAt() { return startedAt; }
    public void setStartedAt(Instant startedAt) { this.startedAt = startedAt; }

    public Instant getCompletedAt() { return completedAt; }
    public void setCompletedAt(Instant completedAt) { this.completedAt = completedAt; }

    public Metrics getMetrics() { return metrics; }
    public void setMetrics(Metrics metrics) { this.metrics = metrics; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
