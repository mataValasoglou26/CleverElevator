package io.github.cleverelevator.elevator;
import io.github.cleverelevator.common.ElevatorStatusDto;
import org.springframework.stereotype.Component;

@Component
/* Προσομοίωση λειτουργίας/τρέχουσας κατάστασης ανελκυστήρσ */
public class ElevatorDisplay {

/*Εμφάνιση τρέχουσας κατάστασης ανελκυστήρα */ 
    public void printStatus(ElevatorStatusDto elevator) {
        System.out.println("Elevator=" + elevator.getElevatorId());
        System.out.println("State:" + elevator.getOperatingState());
        System.out.println("Floor:" + elevator.getCurrentFloor());
        System.out.println("Direction:" + elevator.getDirection());
        System.out.println("Doors:" + elevator.getDoorState());
        System.out.println("Next Stop/Stops" + elevator.getNextStops());
        System.out.println("-----------------------");
    }
}
