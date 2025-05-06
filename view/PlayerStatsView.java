package view;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;


public class PlayerStatsView {
    public void start(Stage stage) {
        VBox root = new VBox(15);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.TOP_CENTER);

        HBox searchBar = new HBox(10);
        searchBar.setAlignment(Pos.CENTER);

        TextField searchField = new TextField();
        searchField.setPromptText("Search...");

        ComboBox<String> filterBox = new ComboBox<>(FXCollections.observableArrayList(
                "All", "Player Name", "Scored Between", "Online", "Inactive"
        ));
        filterBox.setValue("All");

        searchBar.getChildren().addAll(searchField, filterBox);

        TableView<String> table = new TableView<>();
        table.setPlaceholder(new Label("No player data"));

        root.getChildren().addAll(searchBar, table);

        Scene scene = new Scene(root, 600, 400);
        stage.setTitle("Player Stats");
        stage.setScene(scene);
        stage.show();
    }
}
