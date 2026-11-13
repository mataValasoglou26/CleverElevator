package io.github.cleverelevator.central;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.Map;

@SpringBootApplication
public class CentralApplication {
    public static void main(String[] args) {
        SpringApplication app = new SpringApplication(CentralApplication.class);
        app.setDefaultProperties(Map.of("server.port", "8080"));
        app.run(args);
    }
}
