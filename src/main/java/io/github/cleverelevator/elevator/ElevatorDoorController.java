package io.github.cleverelevator.elevator;
import io.github.cleverelevator.common.ElevatorStatusDto;
import org.springframework.stereotype.Component;




/* Προσομοίωση λειτουργίας/τρέχουσας κατάστασης ανελκυστήρα */
@Component
public class ElevatorDoorController {
    private final ElevatorDisplay display;
    private final ElevatorConfig config;

    public ElevatorDoorController(ElevatorDisplay display, ElevatorConfig config) {
        this.display = display;
        this.config = config;
    }

/*Η μέθοδος αναπαριστά την ρεαλιστική αναμονή παύσεων στο άνοιγμα και κλείσιμο των θυρών*/
    public void operateDoors(ElevatorStatusDto elevator) {

        try {

            elevator.setDoorState("OPENING");
            display.printStatus(elevator);
            Thread.sleep(config.getDoorMoveTimeMs());

            elevator.setDoorState("OPEN");
            display.printStatus(elevator);
            Thread.sleep(config.getDoorOpenTimeMs());

            elevator.setDoorState("CLOSING");
            display.printStatus(elevator);
            Thread.sleep(config.getDoorMoveTimeMs());

        elevator.setDoorState("CLOSED");
        display.printStatus(elevator);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Technical issue");
        }
    }
}
