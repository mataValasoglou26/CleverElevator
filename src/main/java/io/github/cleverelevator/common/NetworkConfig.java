package io.github.cleverelevator.common;

import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Properties;

// Κλάση ρυθμίσεων δικτύου που διαμοιράζεται σε όλα τα υποσυστήματα.
// Ορίζει το host, τις θύρες επικοινωνίας και κατασκευάζει τις βασικές διευθύνσεις URL.
@Component
public class NetworkConfig {
    private static final int MAX_ELEVATORS = 20;
    private static final int MAX_ELEVATOR_INDEX = MAX_ELEVATORS - 1;

    private final String host;
    private final int centralPort;
    private final int evaluationPort;
    private final int elevatorBasePort;

    // Το Spring χρησιμοποιεί αυτόν τον constructor (χωρίς παραμέτρους) γιατί η κλάση έχει δύο constructors και κανένας δεν έχει annotation.
    // Ο constructor με παραμέτρους προορίζεται για tests.
    // Φορτώνει τις ρυθμίσεις δικτύου από το αρχείο building.properties.
    public NetworkConfig() {
        Properties networkProperties = new Properties();
        try (var input = getClass().getClassLoader().getResourceAsStream("building.properties")) {
            if (input == null) {
                throw new RuntimeException("building.properties not found");
            }
            networkProperties.load(input);
            this.host = getRequiredStringProperty(networkProperties, "network.host");
            this.centralPort = getRequiredIntProperty(networkProperties, "network.central-port");
            this.evaluationPort = getRequiredIntProperty(networkProperties, "network.evaluation-port");
            this.elevatorBasePort = getRequiredIntProperty(networkProperties, "network.elevator-base-port");
        } catch (IOException e) {
            throw new RuntimeException("Could not load network configuration", e);
        }

        validateParameters();
    }
    // TODO: Οι δύο παρακάτω μέθοδοι επαναλαμβάνονται στην BuildingConfig και θα πρέπει να ενοποιηθούν σε βοηθητική κλάση.
    // Διαβάζει μια υποχρεωτική ιδιότητα από το αρχείο και την μετατρέπει σε ακέραιο.
    private static int getRequiredIntProperty(Properties networkProperties, String keyName) {
        String value = getRequiredStringProperty(networkProperties, keyName);
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Property '" + keyName + "' must be a valid integer, but got: '" + value + "'", e);
        }
    }

    // Διαβάζει μια υποχρεωτική ιδιότητα από το αρχείο και την μετατρέπει σε String.
    private static String getRequiredStringProperty(Properties networkProperties, String keyName) {
        String value = networkProperties.getProperty(keyName);
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Property '" + keyName + "' cannot be null or empty");
        }
        return value.trim();
    }

    // Εναλλακτικός constructor για χειροκίνητο ορισμό των παραμέτρων δικτύου (π.χ. σε tests).
    public NetworkConfig(String host, int centralPort, int evaluationPort, int elevatorBasePort) {
        this.host = host;
        this.centralPort = centralPort;
        this.evaluationPort = evaluationPort;
        this.elevatorBasePort = elevatorBasePort;
        validateParameters();
    }

    // Ελέγχει ότι το host δεν είναι κενό και ότι οι θύρες βρίσκονται εντός επιτρεπτών ορίων χωρίς επικαλύψεις.
    private void validateParameters() {
        if (host == null || host.isBlank()) {
            throw new IllegalArgumentException("host cannot be null or blank");
        }
        validatePort("central", centralPort);
        validatePort("evaluation", evaluationPort);
        validatePort("elevator base", elevatorBasePort);
        int lastElevatorPort = elevatorBasePort + MAX_ELEVATOR_INDEX;

        if (lastElevatorPort > 65535) {
            throw new IllegalArgumentException("Elevator port " + MAX_ELEVATORS + " (" + lastElevatorPort + ") is out of range for base port " + elevatorBasePort);
        }
        if (centralPort == evaluationPort) {
            throw new IllegalArgumentException("central port and evaluation port cannot be equal, received: " + centralPort + ", " + evaluationPort);
        }
        validateNoElevatorPortOverlap("central", centralPort, lastElevatorPort);
        validateNoElevatorPortOverlap("evaluation", evaluationPort, lastElevatorPort);
    }

    // Επαληθεύει ότι μια θύρα ανήκει στο έγκυρο εύρος μη δεσμευμένων θυρών (1024 - 65535).
    private void validatePort(String name, int port) {
        if (port < 1024 || port > 65535) {
            throw new IllegalArgumentException(name + " port must be between 1024 and 65535, received port is " + port);
        }
    }

    // Ελέγχει ότι μια θύρα δεν επικαλύπτεται με το εύρος θυρών που προορίζεται για τους ανελκυστήρες.
    private void validateNoElevatorPortOverlap(String name, int port, int lastElevatorPort) {
        if (port >= elevatorBasePort && port <= lastElevatorPort) {
            throw new IllegalArgumentException(name + " port cannot be within the elevator port range (" + elevatorBasePort + " to " + lastElevatorPort + ") received port is " + port);
        }
    }

    public String getHost() {
        return host;
    }

    public int getCentralPort() {
        return centralPort;
    }

    public int getEvaluationPort() {
        return evaluationPort;
    }

    // Υπολογίζει τη θύρα ενός ανελκυστήρα βάσει του αναγνωριστικού του γράμματος ("A" έως "T").
    public int getElevatorPort(String elevatorId) {
        if (elevatorId == null || elevatorId.isBlank()) {
            throw new IllegalArgumentException("elevator id cannot be null or blank, received: " + elevatorId);
        }
        if (elevatorId.length() > 1) {
            throw new IllegalArgumentException("elevator id must not exceed 1 character, received: " + elevatorId);
        }
        char id = elevatorId.charAt(0);
        char lastElevatorId = (char) ('A' + MAX_ELEVATOR_INDEX);
        if (id < 'A' || id > lastElevatorId) {
            throw new IllegalArgumentException("elevator id must be between A and " + lastElevatorId + ", received: " + elevatorId);
        }
        return elevatorBasePort + id - 'A';
    }

    // Κατασκευάζει τη βασική διεύθυνση URL συνδυάζοντας το host και τη δοθείσα θύρα.
    private String buildUrl(int port) {
        return "http://" + host + ":" + port;
    }

    // Επιστρέφει τη βασική διεύθυνση URL του κεντρικού συστήματος ελέγχου.
    public String getCentralUrl() {
        return buildUrl(centralPort);
    }

    // Επιστρέφει τη βασική διεύθυνση URL του συστήματος αξιολόγησης.
    public String getEvaluationUrl() {
        return buildUrl(evaluationPort);
    }

    // Επιστρέφει τη βασική διεύθυνση URL ενός συγκεκριμένου ανελκυστήρα βάσει του ID του.
    public String getElevatorUrl(String elevatorId) {
        return buildUrl(getElevatorPort(elevatorId));
    }
}
