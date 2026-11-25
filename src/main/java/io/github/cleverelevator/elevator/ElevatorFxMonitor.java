package io.github.cleverelevator.elevator;

import java.beans.EventHandler;
import java.net.http.HttpClient;
import java.util.ArrayList;
import java.util.List;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class ElevatorFxMonitor extends Application {

    private static final int MAX_FLOOR = 5;
    private static final double FLOOR_HEIGHT = 62.0;
    private static final double CABIN_WIDTH = 124.0;
    private static final double CABIN_HEIGHT = 50.0;

    //elevator state 
    private String elevatorId = "A";
    private String operatingState = "NORMAL";
    private int currentFloor = 0;
    private String direction = "IDLE";
    private String lastRenderedDoorState = "CLOSED";
    private double currentWeightKg = 150.0;
    private final List<Integer> nextStops = new ArrayList<>();

    private boolean isLiveMode = false;
    private final HttpClient httpClient = HttpClient.newHttpClient();

    //graphics UI
    private Pane cabinBox;
    private Rectangle cabinBackground;
    private Rectangle leftDoor;
    private Rectangle rightDoor;
    private Label cabinText;
    private Label statusLabel;
    private Label detailsLabel;
    private Label modeInfoLabel;
    private TextField urlField;

    //
    public static class Launcher {
        public static void main(String[] args) {
            Application.launch(ElevatorFxMonitor.class, args);
        }
    }

    @Override 
    public void start(Stage primaryStage) {
        //
        urlField = new TextField("http://localhost:8000/api/elevators/A");
        urlField.setPrefWidth(270);

        Button liveBtn = new Button("Live Connection");
        Button demoBtn = new Button("Demo Function");

        EventHandler<ActionEvent> modeHandler = new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent e) {
                if (e.getSource() == liveBtn) {
                    isLiveMode = true;
                    modeInfoLabel.setText("Live REST from:" + urlField.getText());
                    refreshUi();
                }
            }
        }

}

live Btn.setOnAction(modelHandler);
demoBtn.setOnAction(modelHandler);

HBox topBar = new HBox(10, new Label("REST URL:"), urlField, liveBtn, demoBtn);
topBar.setPadding(new Insets(12));
topBar.setAlignment(Pos.CENTER_LEFT);
topBar.setStyle("-fx-background-color: #f8fafc; -fx-border-color: #cbd5e1; -fx-border-radius: 6;");

//
double shaftHeight = (MAX_FLOOR + 1) * FLOOR_HEIGHT + 20;
Pane shaftPane = new Pane();
shaftPane.setPrefSize("-fx-background-color: #e2e8f0; -fx-border-color: #64748b; -fx-border-width: 2; -fx-border-radius: 6;");

for (int f=0; f<=MAX_FLOOR; f++) {
    double y = (MAX_FLOOR - f) * FLOOR_HEIGHT + 12;
    Label floorLbl = new Label("FLOOR" + f);
    floorLbl.setStyle("-fx-font-weight: bold; -fx-text-fill: #475569;");
    floorLbl.setLayoutX(12);
    floorLbl.setLayoutY(y + 16);
    shaftPane.getChildren().add(floorLbl);

    if (f > 0) {
        Line divider = new Line(8, y + CABIN_HEIGHT + 6, 225, y + CABIN_HEIGHT + 6);
        divider.setStroke(Color.web(#94a3b8));
        divider.getStrokeDashArray().addAll(4.0, 4.0);
        shaftPane.getChildren().add(divider);
    }
}

//siromenes doors
cabinBox = new Pane();
cabinBox.setPrefSize(CABIN_WIDTH, CABIN_HEIGHT);
cabinBox.setLayoutX(92);
cabinBox.setClip(new Rectangle(CABIN_WIDTH, CABIN_HEIGHT));

cabinBackground = new Rectangle(CABIN_WIDTH, CABIN_HEIGHT, Color.web("#0f172a"));
cabinBackground.setArcWidth(8);
cabinBackground.setArcHeight(8);

leftDoor =  new Rectangle(CABIN_WIDTH / 2.O, CABIN_HEIGHT, Color.web("#475569"));
leftDoor.setStroke(Color.web("1e293b"));

rightDoor = new Rectangle(CABIN_WIDTH / 2.0, CABIN_HEIGHT, Color.web("#475569"));
rightDoor.setLayoutX(CABIN_WIDTH / 2.0);
rightDoor.setStroke(Color.web("#1e293b"));

cabinText = new Label("A • 0");
cabinText.setStyle("-fx-text-fill: white; -fx-font-weight: bold; -fx-background-color: rgba(15, 23, 42, 0.75); -fx-padding: 2 8 2 8; -fx-background-radius: 4;");
cabinText.setLayoutX(38);
cabinText.setLayoutY(14);

cabin.getChilder().addAll(cabinBackground, leftDoor, rightDoor, cabinText);
shaftPane.getChildren().add(cabinBox);

//right side
statusLabel = new Label();
statusLabel.setStule("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #0f172a;");

detailsLabel = new Label();
 detailsLabel.setStyle("-fx-font-size: 14px; -fx-line-spacing: 4px;");

Button emergencyBtn = new Button("EMERGENCY STOP");
emergencyBtn.setStyle("-fx-background-color: #dc2626; -fx-text-fill: white; -fx-font-weight: bold;");

Button resetBtn = new Button("Reset");

EventHandler<ActionEvent> controlHandler = new EventHandler<ActionEvent>() {
    @Override
    public void handle(ActionEvent e) {
        if (e.getSource() == emergencyBtn) {
            triggerDemoEmergency();
        } else if (e.getSource() == resetBtn) {
            resetDemo;
        } else if (e.getSource() instanceof Button) {
            Button clicked = (Button) e.getSource();
            int targetFloor = Integer.parseInt(clicked.getText());
            queueDemoStop(targetFloor);
        }
    }
};

emergencyBtn.setOnAction(controlHandler);
resetBtn.setOnAction(controlHandler);

HBox floorButtons = new HBox(8);
for (int f = 0; f <= MAX_FLOOR; f++) {
    Button btn =  new Button(String.valueOf(f));
    btn.setPrefWidth(controlHandler);
    floorButtons.getChildren().add(btn);
}

HBox actionButtons = new Label("Demo" (type a floor));
modeInfoLabel.setStyle("-fx-text-fill: #475569; -fx-font-size: 12px;");

VBox rightPanel = new VBox(14, statusLabel, detailsLabel, new Label("simulation: calling floor"),
floorButtons, actionButtons, modeInfoLabel);

rightPanel.setPadding(new Insets(10, 15, 10, 22));

BorderPane root = new BorderPane();
root.setTop(topBar);
root.setLeft(shaftPane);
root.setCenter(rightPanel);
root.setPadding(new Insets(12));
root.setStyle("-fx-background-color: #f1f5f9;");

//broxos enhmerosis






}
