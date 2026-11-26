package io.github.cleverelevator.elevator;

import io.github.cleverelevator.common.BuildingConfig;
import io.github.cleverelevator.common.NetworkConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

import java.util.Map;

/**
 * Main startup class for the elevator subsystem.
 * Each instance receives the elevator's identifier letter as an argument
 * and starts on its own dedicated network port.
 */
@SpringBootApplication
@EnableScheduling
public class ElevatorApplication {

        public static void main(String[] args) {
                // Load building parameters and network topology before Spring starts
                BuildingConfig buildingConfig = new BuildingConfig();
                NetworkConfig elevatorNetwork = new NetworkConfig();

                // 1. Check that the elevator's identifier letter was provided in the startup arguments
                if (args.length == 0 || args[0].isBlank()) {
                        throw new IllegalArgumentException("Elevator letter required as an argument (e.g., A, B).");
                }

                // 2. Read the elevator ID from the first argument
                String elevatorId = args[0];

                // 3. Validate that the identifier belongs to the building's valid elevators
                if (!buildingConfig.getElevatorIds().contains(elevatorId)) {
                        throw new IllegalArgumentException(
                                "Elevator ID " + elevatorId + " does not exist. Valid values are: " + buildingConfig.getElevatorIds()
                        );
                }

                // 4. Calculate the corresponding network port (e.g., 8082 for A, 8083 for B)
                String port = String.valueOf(elevatorNetwork.getElevatorPort(elevatorId));

                // 5. Configure the port and start the Spring Boot server
                SpringApplication app = new SpringApplication(ElevatorApplication.class);
                app.setDefaultProperties(Map.of("server.port", port));
                app.run(args);
        }
}
