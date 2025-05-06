package view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class UpdateTimeView {
    public void start(Stage stage) {
        VBox root = new VBox(15);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);

        Button waitingTimeBtn = new Button("Waiting Time");
        Button guessingTimeBtn = new Button("Guessing Time");
        Button backBtn = new Button("Back");

        root.getChildren().addAll(waitingTimeBtn, guessingTimeBtn, backBtn);

        Scene scene = new Scene(root, 300, 200);
        stage.setTitle("Update Time");
        stage.setScene(scene);
        stage.show();
    }
}
