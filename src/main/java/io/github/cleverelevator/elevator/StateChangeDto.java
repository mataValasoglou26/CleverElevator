package io.github.cleverelevator.elevator;

public class StateChangeDto {
    //This class changes elevator's state

    private String state;

    public StateChangeDto() {}

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }
}
