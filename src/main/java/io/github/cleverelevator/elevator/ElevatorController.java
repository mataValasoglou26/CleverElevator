package io.github.cleverelevator.elevator;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/elevators")
public class ElevatorController {

    //CentralController sends a new stop
    @PostMapping("/{elevatorId}/stops")
    public ResponseEntity<String> addStop(@PathVariable String elevatorId, @RequestBody StopCommandDto command) {
        //Elevator saves and sends request
        return ResponseEntity.ok("{\"status\": 200}");
    }

    //Central controller requests elevator's status
    @GetMapping("/{elevatorId}/status")
    public ResponseEntity<String> getStatus(@PathVariable String elevatorId) {
        //This is a mock.We want to add weight,door status,current floor
        return ResponseEntity.ok("{\"elevatorId\": \" " + elevatorId + "\", \"operatingState\": \"NORMAL\"}");
    }

    //This is for emergencies
    @PostMapping("/{elevatorId}/state")
    public ResponseEntity<String> triggerEmergencyState(@PathVariable String elevatorId, @RequestBody StateChangeDto state) {
        //This is a mock
        return ResponseEntity.ok("{\"status\": 200, \"message\": \"State updated\"}");
    }


}
