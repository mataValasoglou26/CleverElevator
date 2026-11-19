package io.github.cleverelevator.elevator;

import io.github.cleverelevator.common.ElevatorResponseDto;
import io.github.cleverelevator.common.ElevatorStatusDto;
import io.github.cleverelevator.common.StopCommandDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/elevators")
public class ElevatorController {

    //CentralController sends a new stop
    @PostMapping("/{elevatorId}/stops")
    public ResponseEntity<ElevatorResponseDto> addStop(@PathVariable String elevatorId, @RequestBody StopCommandDto command) {
        //Elevator saves and sends request
        ElevatorResponseDto response = new ElevatorResponseDto(200, "Stop added successfully");
        return ResponseEntity.ok(response);
    }

    //Central controller requests elevator's status
    @GetMapping("/{elevatorId}/status")
    public ResponseEntity<ElevatorStatusDto> getStatus(@PathVariable String elevatorId) {
        //This is a mock.
        ElevatorStatusDto status = new ElevatorStatusDto(elevatorId, "NORMAL", 3, "UP", "CLOSED", 320.5, List.of(5, 2, 3));
        return ResponseEntity.ok(status);
    }

    //This is for emergencies
    @PostMapping("/{elevatorId}/state")
    public ResponseEntity<ElevatorResponseDto> triggerEmergencyState(@PathVariable String elevatorId, @RequestBody StateChangeDto state) {
        //This is a mock

        ElevatorResponseDto response = new ElevatorResponseDto(200, "State updated to: " + state.getState());
        return ResponseEntity.ok(response);
    }


}
