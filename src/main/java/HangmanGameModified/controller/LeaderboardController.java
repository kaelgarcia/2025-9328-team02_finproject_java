package HangmanGameModified.LeaderBoard.controller;

import HangmanGameModified.HomeScreen.controller.HomeScreenController;
import HangmanGameModified.client.GameClient;
import WhatsTheWord.PlayerStats;
import javafx.application.Platform;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

import java.io.IOException;

public class LeaderboardController {
    @FXML private TableView<PlayerStats> leaderboardTable;
    @FXML private TableColumn<PlayerStats, String> usernameColumn;
    @FXML private TableColumn<PlayerStats, Number> winsColumn;
    @FXML private TableColumn<PlayerStats, Number> gamesPlayedColumn;
    @FXML private Label currentPlayerRankLabel;
    @FXML private Button backButton;
    
    private GameClient client;
    private Stage primaryStage;
    
    public void initialize(Stage primaryStage, GameClient client) {
        this.primaryStage = primaryStage;
        this.client = client;
        
        // Set up the table columns
        usernameColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().username));
        winsColumn.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().totalWins));
        gamesPlayedColumn.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().gamesPlayed));
        
        // Load leaderboard data
        loadLeaderboard();
    }
    
    private void loadLeaderboard() {
        // Get top 5 players
        PlayerStats[] topPlayers = client.getTopPlayers(5);
        
        // Add to table
        leaderboardTable.setItems(FXCollections.observableArrayList(topPlayers));
        
        // Find current player's rank
        findCurrentPlayerRank();
    }
    
    private void findCurrentPlayerRank() {
        String currentUser = client.getCurrentUser();
        
        // Get all players to find current player's rank
        PlayerStats[] allPlayers = client.getTopPlayers(100);
        
        int rank = 0;
        PlayerStats currentPlayerStats = null;
        
        for (int i = 0; i < allPlayers.length; i++) {
            if (allPlayers[i].username.equals(currentUser)) {
                rank = i + 1;
                currentPlayerStats = allPlayers[i];
                break;
            }
        }
        
        if (rank > 0 && currentPlayerStats != null) {
            currentPlayerRankLabel.setText("Your Rank: #" + rank + 
                    " (Wins: " + currentPlayerStats.totalWins + 
                    ", Games: " + currentPlayerStats.gamesPlayed + ")");
        } else {
            currentPlayerRankLabel.setText("You haven't played any games yet");
        }
    }
    
    @FXML
    private void handleBack(ActionEvent event) {
        showHomeScreen();
    }
    
    private void showHomeScreen() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/home_screen.fxml"));
            Parent root = loader.load();
            
            HomeScreenController controller = loader.getController();
            controller.initialize(primaryStage, client);
            
            Scene scene = new Scene(root);
            primaryStage.setScene(scene);
            primaryStage.setTitle("What's The Word - Home");
            primaryStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
