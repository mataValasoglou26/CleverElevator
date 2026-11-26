package io.github.cleverelevator.elevator;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import io.github.cleverelevator.common.ElevatorResponseDto;
import io.github.cleverelevator.common.ElevatorStatusDto;
import io.github.cleverelevator.common.StopCommandDto;


public class ElevatorLiveController {

    private final ElevatorEngine elevatorEngine;

    public ElevatorLiveController(ElevatorEngine elevatorEngine) {
        this.elevatorEngine = elevatorEngine;
    }

    //Added new stop for real elevator
    public ResponseEntity<ElevatorResponseDto> addStop(
        @PathVariable String elevatorId, 
        @RequestBody StopCommandDto command) {
            try {
                elevatorEngine.addStop(elevatorId, command.getPickupFloor());
                elevatorEngine.addStop(elevatorId, command.getDropoffFloor());
                return ResponseEntity.ok(new ElevatorResponseDto(200, "Stop added successfully"));

            } catch (IllegalArgumentException e) {
                return ResponseEntity.badRequest().body(new ElevatorResponseDto(400, e.getMessage()));
            }
        }

    @GetMapping("/{elevatorId}/status")
    public ResponseEntity<ElevatorStatusDto> getStatus(@PathVariable String elevatorId) {
        try{
            ElevatorStatusDto status = elevatorEngine.getElevatorStatus(elevatorId);
            return ResponseEntity.ok(status);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    //when the elevator state changes
    @PostMapping("/{elevatorId}/state")
    public ResponseEntity<ElevatorResponseDto> updateState(
        @PathVariable String elevatorId,
        @RequestBody StateChangeDto state) {
            try {
                elevatorEngine.updateOperatingState(elevatorId, state.getState());
                return ResponseEntity.ok(new ElevatorResponseDto(200, "State updated to:" + state.getState()));
            } catch (IllegalArgumentException e) {
                return ResponseEntity.badRequest().body(new ElevatorResponseDto(400, e.getMessage()));
            }
    }
}
