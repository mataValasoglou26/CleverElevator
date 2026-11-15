package io.github.cleverelevator.common;

public class NoElevatorAvailableException extends RuntimeException {
    public NoElevatorAvailableException(String message) {
        super(message);
    }
}
