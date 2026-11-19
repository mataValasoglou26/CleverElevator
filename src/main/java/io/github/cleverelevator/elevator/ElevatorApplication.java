package io.github.cleverelevator.elevator;

import io.github.cleverelevator.common.BuildingConfig;
import io.github.cleverelevator.common.NetworkConfig;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Map;

/**
 * Κύρια κλάση εκκίνησης του υποσυστήματος ανελκυστήρων.
 * Κάθε στιγμιότυπο δέχεται το αναγνωριστικό γράμμα του ανελκυστήρα ως όρισμα
 * και εκκινεί στη δική του αποκλειστική θύρα δικτύου.
 */
@SpringBootApplication
public class ElevatorApplication {

        public static void main(String[] args) {
                // Φόρτωση των παραμέτρων του κτιρίου και της τοπολογίας δικτύου πριν την εκκίνηση του Spring
                BuildingConfig buildingConfig = new BuildingConfig();
                NetworkConfig elevatorNetwork = new NetworkConfig();

                // 1. Έλεγχος ότι δόθηκε το αναγνωριστικό γράμμα του ανελκυστήρα στα ορίσματα εκκίνησης
                if (args.length == 0 || args[0].isBlank()) {
                        throw new IllegalArgumentException("Elevator letter required as an argument (e.g., A, B).");
                }

                // 2. Ανάγνωση του αναγνωριστικού (ID) του ανελκυστήρα από το πρώτο όρισμα
                String elevatorId = args[0];

                // 3. Επικύρωση ότι το αναγνωριστικό ανήκει στους έγκυρους ανελκυστήρες του κτιρίου
                if (!buildingConfig.getElevatorIds().contains(elevatorId)) {
                        throw new IllegalArgumentException(
                                "Elevator ID " + elevatorId + " does not exist. Valid values are: " + buildingConfig.getElevatorIds()
                        );
                }

                // 4. Υπολογισμός της αντίστοιχης θύρας δικτύου (π.χ. 8082 για τον Α, 8083 για τον Β)
                String port = String.valueOf(elevatorNetwork.getElevatorPort(elevatorId));

                // 5. Ρύθμιση της θύρας και εκκίνηση του εξυπηρετητή Spring Boot
                SpringApplication app = new SpringApplication(ElevatorApplication.class);
                app.setDefaultProperties(Map.of("server.port", port));
                app.run(args);
        }
}
