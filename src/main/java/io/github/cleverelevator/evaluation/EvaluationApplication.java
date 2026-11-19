package io.github.cleverelevator.evaluation;

import io.github.cleverelevator.common.NetworkConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.Map;

@SpringBootApplication
public class EvaluationApplication {
    public static void main(String[] args) {
        // Το NetworkConfig δημιουργείται εδώ πριν ξεκινήσει το Spring, γιατί η θύρα πρέπει να είναι γνωστή κατά την εκκίνηση.
        NetworkConfig evaluationNetwork = new NetworkConfig();
        String port = String.valueOf(evaluationNetwork.getEvaluationPort());
        SpringApplication app = new SpringApplication(EvaluationApplication.class);
        app.setDefaultProperties(Map.of("server.port", port));
        app.run(args);
    }
}
