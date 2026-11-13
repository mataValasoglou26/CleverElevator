package io.github.cleverelevator.evaluation;

import javax.management.monitor.StringMonitor;

public class ScenarioResponseDto {
    //This class helps with JSON responses

    private String scenarioId;
    private String status;
    private String message;

    public ScenarioResponseDto() {}

    public ScenarioResponseDto(String scenarioId, String status, String message) {
        this.scenarioId = scenarioId;
        this.status = status;
        this.message = message;
    }

    public String getScenarioId() {
        return scenarioId;
    }

    public String getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public void setScenarioId(String scenarioId) {
        this.scenarioId = scenarioId;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
