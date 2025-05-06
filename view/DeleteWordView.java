package view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * DeleteWordView for admins to remove words.
 */
public class DeleteWordView {
    public void start(Stage stage) {
        VBox root = new VBox(15);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);

        Label titleLabel = new Label("Enter Word");
        titleLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

        TextField wordField = new TextField();
        wordField.setPromptText("Enter word to delete...");
        wordField.setStyle("-fx-border-color: black; -fx-border-width: 1px;");

        Button deleteBtn = new Button("Delete");
        Button backBtn = new Button("Back");

        root.getChildren().addAll(titleLabel, wordField, deleteBtn, backBtn);

        Scene scene = new Scene(root, 300, 220);
        stage.setTitle("Delete Word");
        stage.setScene(scene);
        stage.show();
    }
}
