package io.github.cleverelevator.common;

import java.util.ArrayList;
import java.util.List;


//Κλάση παραμέτρων του κτιρίου που διαμοιράζεται σε όλα τα υποσυστήματα.
//Ορίζει το πλήθος ορόφων, ανελκυστήρων και τα έγκυρα όρια ορόφων.


public class BuildingConfig {
    private int totalFloors = 6;
    private int totalElevators = 2;
    private int startingFloor = 0;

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
        return this.startingFloor + this.totalFloors -1;
    }

    public int getTotalFloors() {
        return totalFloors;
    }

    public void setTotalFloors(int totalFloors) {
        this.totalFloors = totalFloors;
    }

    public int getTotalElevators() {
        return totalElevators;
    }

    public void setTotalElevators(int totalElevators) {
        this.totalElevators = totalElevators;
    }

    public int getStartingFloor() {
        return startingFloor;
    }

    public void setStartingFloor(int startingFloor) {
        this.startingFloor = startingFloor;
    }

    //Ελέγχει ότι ο αριθμός ορόφου δεν είναι αρνητικός.
    public boolean isFloorValid(int floor) {
        return floor >=0;
    }

    //Ελέγχει αν ένας όροφος βρίσκεται εντός των έγκυρων ορίων του κτιρίου
    public boolean isFloorInRange(int floor) {
        return (floor >= this.startingFloor && floor <= getTopFloor());
    }
}
