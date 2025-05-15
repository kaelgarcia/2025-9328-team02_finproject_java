package HangmanGameModified.LobbyCreateJoin.controller;

import HangmanGameModified.HomeScreen.controller.HomeScreenController;
import HangmanGameModified.MainGame.controller.GameWaitingController;
import HangmanGameModified.client.GameClient;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import WhatsTheWord.GameException;

import java.io.IOException;

public class JoinLobbyController {
    @FXML private TextField lobbyNameField;
    @FXML private Button joinButton;
    @FXML private Button backButton;
    @FXML private Label errorMessageLabel;
    
    private GameClient client;
    private Stage primaryStage;
    
    public void initialize(Stage primaryStage, GameClient client) {
        this.primaryStage = primaryStage;
        this.client = client;
        
        // Clear error message initially
        errorMessageLabel.setText("");
    }
    
    @FXML
    private void handleJoin(ActionEvent event) {
        String lobbyName = lobbyNameField.getText().trim();
        
        // Input validation
        if (lobbyName.isEmpty()) {
            showError("Lobby name is required");
            return;
        }
        
        try {
            // Try to join the lobby
            String gameId = client.joinLobby(lobbyName);
            if (gameId != null) {
                // Show game screen or waiting screen
                showWaitingScreen(gameId, lobbyName);
            }
        } catch (GameException e) {
            showError("Error joining lobby: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    @FXML
    private void handleBack(ActionEvent event) {
        // Return to home screen
        showHomeScreen();
    }
    
    private void showWaitingScreen(String gameId, String lobbyName) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/game_waiting.fxml"));
            Parent root = loader.load();
            
            GameWaitingController controller = loader.getController();
            controller.initialize(primaryStage, client, gameId, lobbyName);
            
            Scene scene = new Scene(root);
            primaryStage.setScene(scene);
            primaryStage.setTitle("What's The Word - Game");
            primaryStage.show();
        } catch (IOException e) {
            showError("Error loading game screen: " + e.getMessage());
            e.printStackTrace();
        }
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
            showError("Error returning to home screen: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private void showError(String message) {
        Platform.runLater(() -> {
            errorMessageLabel.setText(message);
        });
    }
} 