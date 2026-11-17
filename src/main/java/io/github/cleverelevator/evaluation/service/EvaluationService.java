package io.github.cleverelevator.evaluation.service;

import io.github.cleverelevator.evaluation.model.*;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Service
public class EvaluationService {

    private final Map<String, Scenario> scenarios = new ConcurrentHashMap<>();
    private final ExecutorService executor = Executors.newCachedThreadPool();
    private final RestTemplate restTemplate = new RestTemplate();
    private final Random random = new Random();

    public String startScenario(ScenarioRequest request) {
        String scenarioId = "sim-" + Instant.now().toString().substring(0, 10) + "-" +
                UUID.randomUUID().toString().substring(0, 6);

        Scenario scenario = new Scenario();
        scenario.setScenarioId(scenarioId);
        scenario.setStatus(ScenarioStatus.RUNNING);
        scenario.setConfig(request);
        scenario.setStartedAt(Instant.now());
        scenario.setMessage("Simulation started successfully.");

        scenarios.put(scenarioId, scenario);
        executor.submit(() -> runSimulation(scenarioId));

        return scenarioId;
    }

    public Scenario getScenario(String scenarioId) {
        return scenarios.get(scenarioId);
    }

    public Collection<Scenario> getAllScenarios() {
        return scenarios.values();
    }

    public void stopScenario(String scenarioId) {
        Scenario scenario = scenarios.get(scenarioId);
        if (scenario != null && scenario.getStatus() == ScenarioStatus.RUNNING) {
            scenario.setStatus(ScenarioStatus.FAILED);
            scenario.setMessage("Stopped by user");
            scenario.setCompletedAt(Instant.now());
        }
    }

    private void runSimulation(String scenarioId) {
        Scenario scenario = scenarios.get(scenarioId);
        ScenarioRequest config = scenario.getConfig();
        Instant endTime = scenario.getStartedAt().plus(config.getDurationMinutes(), ChronoUnit.MINUTES);

        List<Double> waitTimes = new ArrayList<>();
        List<Double> journeyTimes = new ArrayList<>();
        int rejections = 0;
        int totalRequests = 0;
        int served = 0;

        while (Instant.now().isBefore(endTime) && scenario.getStatus() == ScenarioStatus.RUNNING) {
            try {
                long sleepMs = (config.getPassengerTrafficScenario() == TrafficScenario.MORNING_UP_PEAK ||
                        config.getPassengerTrafficScenario() == TrafficScenario.EVENING_DOWN_PEAK)
                        ? 500 + random.nextInt(1500)
                        : 1500 + random.nextInt(3500);

                Thread.sleep(sleepMs);

                if (Instant.now().isAfter(endTime) || scenario.getStatus() != ScenarioStatus.RUNNING) break;

                int[] floors = generatePassenger(config.getPassengerTrafficScenario(), config.getTotalFloors());

                Map<String, Integer> body = Map.of(
                        "sourceFloor", floors[0],
                        "destinationFloor", floors[1]
                );

                String url = config.getCentralSystemBaseUrl() + "/api/v1/central/requests";

                try {
                    ResponseEntity<Map> response = restTemplate.postForEntity(url, body, Map.class);
                    totalRequests++;

                    if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null
                            && response.getBody().get("assignedElevator") != null) {
                        served++;
                        waitTimes.add(5.0 + random.nextDouble() * 35);
                        journeyTimes.add(15.0 + random.nextDouble() * 75);
                    } else {
                        rejections++;
                    }
                } catch (Exception e) {
                    rejections++;
                }

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }

        Metrics metrics = scenario.getMetrics();
        metrics.setTotalPassengersServed(served);
        metrics.setTotalRequests(totalRequests);
        metrics.setOverloadedRejections(rejections);
        metrics.setAverageWaitTimeSeconds(waitTimes.isEmpty() ? 0 : round(waitTimes.stream().mapToDouble(d -> d).average().orElse(0)));
        metrics.setAverageJourneyTimeSeconds(journeyTimes.isEmpty() ? 0 : round(journeyTimes.stream().mapToDouble(d -> d).average().orElse(0)));
        metrics.setMaxWaitTimeSeconds(waitTimes.isEmpty() ? 0 : round(waitTimes.stream().mapToDouble(d -> d).max().orElse(0)));

        scenario.setStatus(ScenarioStatus.COMPLETED);
        scenario.setCompletedAt(Instant.now());
        scenario.setMessage("Simulation completed. Served " + served + "/" + totalRequests + " passengers.");
    }

    private int[] generatePassenger(TrafficScenario scenario, int totalFloors) {
        int source, dest;
        switch (scenario) {
            case MORNING_UP_PEAK -> {
                source = random.nextDouble() < 0.85 ? 0 : random.nextInt(totalFloors);
                dest = 1 + random.nextInt(Math.max(1, totalFloors - 1));
            }
            case EVENING_DOWN_PEAK -> {
                source = random.nextDouble() < 0.85 ? 1 + random.nextInt(Math.max(1, totalFloors - 1)) : 0;
                dest = random.nextDouble() < 0.8 ? 0 : random.nextInt(totalFloors);
            }
            default -> {
                source = random.nextInt(totalFloors);
                dest = random.nextInt(totalFloors);
            }
        }
        if (source == dest) dest = (dest + 1) % totalFloors;
        return new int[]{source, dest};
    }

    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
