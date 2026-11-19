package io.github.cleverelevator.central;

import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Properties;

// Εσωτερικές ρυθμίσεις που αφορούν αποκλειστικά το Κεντρικό Σύστημα.
// Διαχειρίζεται τις παραμέτρους επικοινωνίας και χρονικών ορίων (requestTimeoutMs).
// TODO: Θα επεκταθεί με τις ρυθμίσεις του poller (pollingIntervalMs, maxConsecutiveFailures, maxStatusAgeMs) μόλις υλοποιηθεί η περιοδική παρακολούθηση των ανελκυστήρων.
@Component
public class CentralConfig {
    private final int requestTimeoutMs;

    // Το Spring χρησιμοποιεί αυτόν τον constructor (χωρίς παραμέτρους) γιατί η κλάση έχει δύο constructors και κανένας δεν έχει annotation.
    // Ο constructor με παραμέτρους προορίζεται για tests.
    // Φορτώνει τις ρυθμίσεις του κεντρικού συστήματος από το αρχείο central.properties.
    public CentralConfig() {
        Properties centralProperties = new Properties();
        try (var input = getClass().getClassLoader().getResourceAsStream("central.properties")) {
            if (input == null) {
                throw new RuntimeException("central.properties not found");
            }
            centralProperties.load(input);
            this.requestTimeoutMs = getRequiredIntProperty(centralProperties, "central.request-timeout-ms");
        } catch (IOException e) {
            throw new RuntimeException("Could not load central configuration", e);
        }

        validateParameters();
    }

    // TODO: Η μέθοδος ανάγνωσης ιδιοτήτων επαναλαμβάνεται στις BuildingConfig και NetworkConfig και θα πρέπει να ενοποιηθεί σε βοηθητική κλάση.
    // Διαβάζει μια υποχρεωτική ιδιότητα από το αρχείο και την μετατρέπει σε ακέραιο.
    private static int getRequiredIntProperty(Properties centralProperties, String keyName) {
        String value = centralProperties.getProperty(keyName);
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Property '" + keyName + "' cannot be null or empty");
        }

        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Property '" + keyName + "' must be a valid integer, but got: '" + value + "'", e);
        }
    }

    // Εναλλακτικός constructor για χειροκίνητο ορισμό των παραμέτρων (π.χ. σε tests).
    public CentralConfig(int requestTimeoutMs) {
        this.requestTimeoutMs = requestTimeoutMs;
        validateParameters();
    }

    // Ελέγχει ότι το χρονικό όριο αιτήματος είναι θετικός αριθμός.
    private void validateParameters() {
        if (requestTimeoutMs <= 0) {
            throw new IllegalArgumentException("Request timeout must be greater than 0, received: " + requestTimeoutMs);
        }
    }

    public int getRequestTimeoutMs() {
        return requestTimeoutMs;
    }
}
