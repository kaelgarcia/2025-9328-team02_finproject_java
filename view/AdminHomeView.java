package view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class AdminHomeView {
    public void start(Stage stage) {
        VBox root = new VBox(15);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(20));

        Button playerStatsBtn = new Button("Player Stats");
        Button createWordBtn = new Button("Create Word");
        Button deleteWordBtn = new Button("Delete Word");
        Button updateTimeBtn = new Button("Update Time");


        playerStatsBtn.setPrefWidth(200);
        createWordBtn.setPrefWidth(200);
        deleteWordBtn.setPrefWidth(200);
        updateTimeBtn.setPrefWidth(200);


        root.getChildren().addAll(playerStatsBtn, createWordBtn, deleteWordBtn, updateTimeBtn);

        Scene scene = new Scene(root, 400, 350);
        stage.setTitle("Admin Home");
        stage.setScene(scene);
        stage.show();
    }
}
