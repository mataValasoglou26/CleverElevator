package io.github.cleverelevator.common;

import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

// Κλάση παραμέτρων του κτιρίου που διαμοιράζεται σε όλα τα υποσυστήματα.
// Ορίζει το πλήθος ορόφων, ανελκυστήρων και τα έγκυρα όρια ορόφων.
@Component
public class BuildingConfig {
    private final int totalFloors;
    private final int totalElevators;

    // Το Spring χρησιμοποιεί αυτόν τον constructor (χωρίς παραμέτρους) γιατί η κλάση έχει δύο constructors και κανένας δεν έχει annotation.
    // Ο constructor με παραμέτρους προορίζεται για tests.
    // Φορτώνει τις ρυθμίσεις του κτιρίου από το αρχείο building.properties.
    public BuildingConfig() {
        Properties buildingProperties = new Properties();
        try (var input = getClass().getClassLoader().getResourceAsStream("building.properties")) {
            if (input == null) {
                throw new RuntimeException("building.properties not found");
            }
            buildingProperties.load(input);
            this.totalFloors = getRequiredIntProperty(buildingProperties, "building.total-floors");
            this.totalElevators = getRequiredIntProperty(buildingProperties, "building.total-elevators");
        } catch (IOException e) {
            throw new RuntimeException("Could not load building configuration", e);
        }

        validateParameters();
    }

    // Διαβάζει μια υποχρεωτική ιδιότητα από το αρχείο και την μετατρέπει σε ακέραιο.
    private int getRequiredIntProperty(Properties buildingProperties, String keyName) {
        String value = buildingProperties.getProperty(keyName);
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
    public BuildingConfig(int totalFloors, int totalElevators) {
        this.totalFloors = totalFloors;
        this.totalElevators = totalElevators;
        validateParameters();
    }

    // Ελέγχει ότι οι όροφοι και οι ανελκυστήρες βρίσκονται εντός των επιτρεπτών ορίων.
    private void validateParameters() {
        if (totalFloors < 3 || totalFloors > 200) {
            throw new IllegalArgumentException("Total floors must be between 3 and 200, received " + totalFloors);
        }
        if (totalElevators < 2 || totalElevators > 20) {
            throw new IllegalArgumentException("Total elevators must be between 2 and 20, received " + totalElevators);
        }
    }

    // Ελέγχει αν ένας όροφος είναι έγκυρος (όχι υπόγειο και όχι πάνω από τον ανώτατο όροφο).
    public void validateFloor(int floor) {
        if (floor < 0  ) {
            throw new InvalidFloorException("This building does not have a basement");
        }
        if (floor > getTopFloor()) {
            throw new InvalidFloorException("This floor: " + floor + " exceeds the top floor");
        }
    }

    // Δημιουργεί τη λίστα με τα IDs των ανελκυστήρων με αλφαβητική σειρά ("A", "B", "C", ...).
    public List<String> getElevatorIds() {
        List<String> elevatorsIds = new ArrayList<>();
        for (int i = 0; i < this.totalElevators; i++) {
            elevatorsIds.add(String.valueOf((char) ('A' + i)));
        }
        return elevatorsIds;
    }

    // Υπολογίζει και επιστρέφει τον υψηλότερο όροφο του κτιρίου (αρίθμηση από το 0).
    public int getTopFloor() {
        return this.totalFloors - 1;
    }

    public int getTotalFloors() {
        return totalFloors;
    }

    public int getTotalElevators() {
        return totalElevators;
    }
}
