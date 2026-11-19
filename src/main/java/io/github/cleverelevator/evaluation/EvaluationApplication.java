package io.github.cleverelevator.evaluation;

import io.github.cleverelevator.common.NetworkConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.Map;

@SpringBootApplication
public class EvaluationApplication {
    public static void main(String[] args) {
        // NetworkConfig is created here before Spring starts, because the port must be known at startup.
        NetworkConfig evaluationNetwork = new NetworkConfig();
        String port = String.valueOf(evaluationNetwork.getEvaluationPort());
        SpringApplication app = new SpringApplication(EvaluationApplication.class);
        app.setDefaultProperties(Map.of("server.port", port));
        app.run(args);
    }
}
