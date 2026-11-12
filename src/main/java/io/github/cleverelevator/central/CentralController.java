package io.github.cleverelevator.central;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/central")
public class CentralController {

    //Αίτημα ενός επιβάτη από διεπαφή χρήστη προς το κεντρικό σύστημα
    public ResponseEntity<String> handlingUsersRequest(@RequestBody UserRequestDto request) {

        //Expecting algorithm for available elevator.This is temporary!
        return ResponseEntity.ok("{\"status\": 200, \"assignedElevator\": \"B\"}");
    }
}
