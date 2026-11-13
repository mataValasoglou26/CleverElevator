package io.github.cleverelevator.central;

public class UserResponseDto {

    //This class is for responses
    private int status;
    private String assignedElevator;

    public UserResponseDto() {}

    public UserResponseDto(int status, String assignedElevator) {
        this.status = status;
        this.assignedElevator = assignedElevator;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public String getAssignedElevator() {
        return assignedElevator;
    }

    public void setAssignedElevator(String assignedElevator) {
        this.assignedElevator = assignedElevator;
    }

}
