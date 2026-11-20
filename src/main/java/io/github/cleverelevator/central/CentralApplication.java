package io.github.cleverelevator.central;

import io.github.cleverelevator.common.NetworkConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.Map;

@SpringBootApplication(scanBasePackages = {
        "io.github.cleverelevator.central",
        "io.github.cleverelevator.common",
})
public class CentralApplication {
    public static void main(String[] args) {
        // NetworkConfig is created here before Spring starts, because the port must be known at startup.
        NetworkConfig centralNetwork = new NetworkConfig();
        String port = String.valueOf(centralNetwork.getCentralPort());
        SpringApplication app = new SpringApplication(CentralApplication.class);
        app.setDefaultProperties(Map.of("server.port", port));
        app.run(args);
    }
}
