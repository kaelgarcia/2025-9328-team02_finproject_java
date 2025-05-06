package view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;


public class EnterTimeView {

    private String timeType = "Time"; // Default, set externally if needed


    public void setTimeType(String timeType) {
        this.timeType = timeType;
    }

    public void start(Stage stage) {
        VBox root = new VBox(15);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);

        Label titleLabel = new Label("Enter " + timeType);
        titleLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        TextField numberInput = new TextField();
        numberInput.setPromptText("Enter time in seconds...");
        numberInput.setStyle("-fx-border-color: black; -fx-border-width: 1px;");

        numberInput.textProperty().addListener((obs, oldVal, newVal) -> {
            if (!newVal.matches("\\d*")) {
                numberInput.setText(newVal.replaceAll("[^\\d]", ""));
            }
        });

        Button enterBtn = new Button("Enter");
        Button backBtn = new Button("Back");

        root.getChildren().addAll(titleLabel, numberInput, enterBtn, backBtn);

        Scene scene = new Scene(root, 300, 200);
        stage.setTitle("Enter " + timeType);
        stage.setScene(scene);
        stage.show();
    }
}
