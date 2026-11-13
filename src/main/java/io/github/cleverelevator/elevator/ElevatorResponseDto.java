package io.github.cleverelevator.elevator;

public class ElevatorResponseDto {

    private int status;
    private String message;

    public ElevatorResponseDto() {}

    public ElevatorResponseDto(int status, String message) {
        this.status = status;
        this.message = message;
    }

    public int getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
