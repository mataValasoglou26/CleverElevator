package io.github.cleverelevator.common;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;


//Κλάση παραμέτρων του κτιρίου που διαμοιράζεται σε όλα τα υποσυστήματα.
//Ορίζει το πλήθος ορόφων, ανελκυστήρων και τα έγκυρα όρια ορόφων.

public class BuildingConfig {
    private final int totalFloors;
    private final int totalElevators;

    public BuildingConfig() {
        Properties buildingProperties = new Properties();
        try (var input = getClass().getClassLoader().getResourceAsStream("building.properties")) {
            if (input == null) {
                throw new RuntimeException("building.properties not found");
            }
            buildingProperties.load(input);
            this.totalFloors = Integer.parseInt(buildingProperties.getProperty("building.total-floors").trim());
            this.totalElevators = Integer.parseInt(buildingProperties.getProperty("building.total-elevators").trim());
        } catch (IOException | NumberFormatException e) {
            throw new RuntimeException("Could not load building configuration", e);
        }

        validateParameters();
    }

    public BuildingConfig(int totalFloors, int totalElevators) {
        this.totalFloors = totalFloors;
        this.totalElevators = totalElevators;
        validateParameters();
    }

    private void validateParameters() {
        if (totalFloors < 3 || totalFloors > 200) {
            throw new IllegalArgumentException("Total floors must be between 3 and 200");
        }
        if (totalElevators < 2 || totalElevators > 20) {
            throw new IllegalArgumentException("Total elevators must be between 2 and 20");
        }
    }

    public void validateFloors(int floor) {
        if (floor < 0) {
            throw new InvalidFloorException("This building does not have a basement");
        }
        if (floor > getTopFloor()) {
            throw new InvalidFloorException("This floor exceeds the top floor");
        }
     }

    /**
     Δημιουργεί και επιστρέφει τη λίστα με τα αναγνωριστικά (IDs) των ανελκυστήρων
     με αλφαβητική σειρά ("A", "B", "C", ...) ανάλογα με το totalElevators.
     */

    public List<String> getElevatorIds() {
        List<String> elevatorsIds = new ArrayList<>();
        for (int i = 0; i < this.totalElevators; i++) {
            elevatorsIds.add(String.valueOf((char) ('A' + i)));
        }
        return elevatorsIds;
    }

    //Υπολογίζει και επιστρέφει τον υψηλότερο όροφο του κτιρίου.
    public int getTopFloor() {
        return this.totalFloors -1;
    }

    public int getTotalFloors() {
        return totalFloors;
    }

    public int getTotalElevators() {
        return totalElevators;
    }
}
