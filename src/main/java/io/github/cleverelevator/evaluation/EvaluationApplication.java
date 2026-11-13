package io.github.cleverelevator.evaluation;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.Map;

@SpringBootApplication
public class EvaluationApplication {
    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(EvaluationApplication.class);
        app.setDefaultProperties(Map.of("server.port", "8082"));
        app.run(args);
    }
}
