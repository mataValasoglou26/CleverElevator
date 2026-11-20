package io.github.cleverelevator.elevator;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component 
/*this class represents the time usage for the elevator in ms */
public class ElevatorConfig{

    @Value("${elevator.floor.travel.time.ms:1000}")
    private long floorTravelTimeMs;

    @Value("${elevator.door.move.time.ms:500}")
    private long doorMoveTimeMs;

    @Value("${elevator.door.open.time.ms:2000}")
    private long doorOpenTimeMs;

    public long getFloorTravelTimeMs() {
        return floorTravelTimeMs;
    }

    public long getDoorMoveTimeMs() {
        return doorMoveTimeMs;
    }

    public long getDoorOpenTimeMs() {
        return doorOpenTimeMs;
    }
}
