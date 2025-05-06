package view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class CreateWordView {
    public void start(Stage stage) {
        VBox root = new VBox(15);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);

        Label titleLabel = new Label("Enter Word");
        titleLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        TextField wordField = new TextField();
        wordField.setPromptText("Enter word...");
        wordField.setStyle("-fx-border-color: black; -fx-border-width: 1px;");

        Button enterBtn = new Button("Enter");
        Button backBtn = new Button("Back");

        root.getChildren().addAll(titleLabel, wordField, enterBtn, backBtn);

        Scene scene = new Scene(root, 300, 220);
        stage.setTitle("Create Word");
        stage.setScene(scene);
        stage.show();
    }
}
