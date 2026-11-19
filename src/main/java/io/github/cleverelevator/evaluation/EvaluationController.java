package io.github.cleverelevator.evaluation;

import io.github.cleverelevator.evaluation.model.Scenario;
import io.github.cleverelevator.evaluation.model.ScenarioRequest;
import io.github.cleverelevator.evaluation.service.EvaluationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/evaluation")
public class EvaluationController {

    private final EvaluationService evaluationService;

    public EvaluationController(EvaluationService evaluationService) {
        this.evaluationService = evaluationService;
    }

    @PostMapping("/scenarios")
    public ResponseEntity<Map<String, Object>> startScenario(@Valid @RequestBody ScenarioRequest request) {
        String scenarioId = evaluationService.startScenario(request);

        Map<String, Object> response = new HashMap<>();
        response.put("scenarioId", scenarioId);
        response.put("status", "RUNNING");
        response.put("message", "Simulation started successfully.");

        return ResponseEntity.status(HttpStatus.ACCEPTED).body(response);
    }

    @GetMapping("/scenarios/{scenarioId}/metrics")
    public ResponseEntity<Map<String, Object>> getMetrics(@PathVariable String scenarioId) {
        Scenario scenario = evaluationService.getScenario(scenarioId);
        if (scenario == null) {
            return ResponseEntity.notFound().build();
        }

        Map<String, Object> response = new HashMap<>();
        response.put("scenarioId", scenario.getScenarioId());
        response.put("status", scenario.getStatus().name());
        response.put("metrics", scenario.getMetrics());
        response.put("startedAt", scenario.getStartedAt());
        response.put("completedAt", scenario.getCompletedAt());
        response.put("message", scenario.getMessage());

        return ResponseEntity.ok(response);
    }

    @GetMapping("/scenarios")
    public ResponseEntity<Map<String, Object>> listScenarios() {
        Collection<Scenario> all = evaluationService.getAllScenarios();
        Map<String, Object> response = new HashMap<>();
        response.put("scenarios", all);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/scenarios/{scenarioId}")
    public ResponseEntity<Map<String, String>> stopScenario(@PathVariable String scenarioId) {
        evaluationService.stopScenario(scenarioId);
        Map<String, String> response = new HashMap<>();
        response.put("status", "stopped");
        response.put("scenarioId", scenarioId);
        return ResponseEntity.ok(response);
    }
}
