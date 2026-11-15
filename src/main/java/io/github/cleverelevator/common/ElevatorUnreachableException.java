package io.github.cleverelevator.common;

public class ElevatorUnreachableException extends RuntimeException {
    public ElevatorUnreachableException(String message, Throwable cause) {
        super(message, cause);
    }
}
