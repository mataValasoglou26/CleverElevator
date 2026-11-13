package io.github.cleverelevator.evaluation;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/evaluation/scenarios")
public class EvaluationController {

    //This method creates a scenario
    @PostMapping
    public ResponseEntity<ScenarioResponseDto> startScenario(@RequestBody ScenarioConfigDto config) {

        ScenarioResponseDto response = new ScenarioResponseDto("sim-10-10-56", "RUNNING", "Simulation started successfully");

        return ResponseEntity.accepted().body(response);
    }

    //This method shows the result
    @GetMapping("/{scenarioId}/metrics")
    public ResponseEntity<MetricsResponseDto> getMetrics(@PathVariable String scenarioId) {
        MetricsResponseDto response = new MetricsResponseDto(scenarioId, "COMPLETED", 142, 12.5, 38.0);

        return ResponseEntity.ok(response);
    }




}
