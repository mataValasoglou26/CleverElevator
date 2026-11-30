package io.github.cleverelevator.elevator;

import java.time.LocalDateTime;
import java. util.ArrayList;
import java.util.List;

public class ElevatorEventLogger {
    private final List<String> events = new ArrayList<>();

    // Records a new event.
    public synchronized void log(String elevatorId, String message) {
        String event = LocalDateTime.now()
                + " | Elevator " + elevatorId
                + " | " + message;
        events.add(event);
        System.out.println(event);
    }

    // Displays all recorded events.
    public synchronized void printEvents() {
        for (int i = 0; i < events.size(); i++) {
            System.out.println(events.get(i));
    }

    }

    // Returns the number of events.
    public synchronized int getEventCount() {
        return events.size();
    }

    // Clears event history.
    public synchronized void clearEvents() {
        events.clear();
    }
}
