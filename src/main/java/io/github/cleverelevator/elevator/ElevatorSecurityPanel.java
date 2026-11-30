package io.github.cleverelevator.elevator;

import javafx.application.Platform;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;

import io.github.cleverelevator.common.ElevatorStatusDto;

public class ElevatorSecurityPanel extends VBox {
    private final Label stateLabel = new Label();
    private final Label floorLabel = new Label();
    private final Label doorLabel = new Label();
    private final Label warningLabel = new Label();

    private final ElevatorWarningService warningService = new ElevatorWarningService();

    public ElevatorSecurityPanel() {
        setSpacing(10);
        setPadding(new Insets(15));
        Label title = new Label("Elevator Security Panel");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        getChildren().addAll(title, stateLabel, floorLabel, doorLabel, warningLabel);
    }

    // Updates the security information.
    public void updatePanel(ElevatorStatusDto elevator) {
        String state = elevator.getOperatingState();
        int floor = elevator.getCurrentFloor();
        String doors = elevator.getDoorState();
        String warning = warningService.getWarning(elevator);

        Platform.runLater(() -> {
            stateLabel.setText("State: " + state);
            floorLabel.setText("Floor: " + floor);
            doorLabel.setText("Doors: " + doors);
            warningLabel.setText("warning");
            if (!"NORMAL".equals(state)) {
                warningLabel.setStyle("-fx-text-fill: red;");
            } else {
                warningLabel.setStyle("-fx-text-fill: green;");

            }

        });
    }
}