package io.github.cleverelevator.central;

import io.github.cleverelevator.common.UserRequestDto;
import io.github.cleverelevator.common.UserResponseDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/central")
public class CentralController {

    //Αίτημα ενός επιβάτη από διεπαφή χρήστη προς το κεντρικό σύστημα
    @PostMapping("/requests")
    public ResponseEntity<UserResponseDto> handlingUsersRequest(@RequestBody UserRequestDto request) {

        //Expecting algorithm for available elevator.This is temporary!
        UserResponseDto response = new UserResponseDto(200, "B");
        return ResponseEntity.ok(response);
    }
}
