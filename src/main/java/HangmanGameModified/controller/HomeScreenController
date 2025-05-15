package HangmanGameModified.HomeScreen.controller;

import HangmanGameModified.LeaderBoard.controller.LeaderboardController;
import HangmanGameModified.LobbyCreateJoin.controller.CreateLobbyController;
import HangmanGameModified.LobbyCreateJoin.controller.JoinLobbyController;
import HangmanGameModified.LoginSignUp.controller.LoginController;
import HangmanGameModified.client.GameClient;
import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;

public class HomeScreenController {
    @FXML private Label welcomeLabel;
    @FXML private Button createLobbyButton;
    @FXML private Button joinLobbyButton;
    @FXML private Button leaderboardButton;
    @FXML private Button logoutButton;
    @FXML private Button adminPanelButton;
    
    private GameClient client;
    private Stage primaryStage;
    
    public void initialize(Stage primaryStage, GameClient client) {
        this.primaryStage = primaryStage;
        this.client = client;
        
        // Set welcome message
        String username = client.getCurrentUser();
        welcomeLabel.setText("Welcome, " + username + "!");
        
        // Show/hide admin button based on user role
        adminPanelButton.setVisible(client.isAdmin());
        adminPanelButton.setManaged(client.isAdmin());
    }
    
    @FXML
    private void handleCreateLobby(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/create_lobby.fxml"));
            Parent root = loader.load();
            
            CreateLobbyController controller = loader.getController();
            controller.initialize(primaryStage, client);
            
            Scene scene = new Scene(root);
            primaryStage.setScene(scene);
            primaryStage.setTitle("What's The Word - Create Lobby");
            primaryStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    @FXML
    private void handleJoinLobby(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/join_lobby.fxml"));
            Parent root = loader.load();
            
            JoinLobbyController controller = loader.getController();
            controller.initialize(primaryStage, client);
            
            Scene scene = new Scene(root);
            primaryStage.setScene(scene);
            primaryStage.setTitle("What's The Word - Join Lobby");
            primaryStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    @FXML
    private void handleLeaderboard(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/leaderboard.fxml"));
            Parent root = loader.load();
            
            LeaderboardController controller = loader.getController();
            controller.initialize(primaryStage, client);
            
            Scene scene = new Scene(root);
            primaryStage.setScene(scene);
            primaryStage.setTitle("What's The Word - Leaderboard");
            primaryStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    @FXML
    private void handleAdminPanel(ActionEvent event) {
        // If user is admin, show admin panel
        if (client.isAdmin()) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/admin_panel.fxml"));
                Parent root = loader.load();
                
                HangmanGameModified.AdminPanel.controller.AdminPanelController controller = loader.getController();
                controller.initialize(primaryStage, client);
                
                Scene scene = new Scene(root);
                primaryStage.setScene(scene);
                primaryStage.setTitle("What's The Word - Admin Panel");
                primaryStage.show();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    
    @FXML
    private void handleLogout(ActionEvent event) {
        client.logout();
        
        // Return to login screen
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/login.fxml"));
            Parent root = loader.load();
            
            LoginController controller = loader.getController();
            controller.initialize(primaryStage, client);
            
            Scene scene = new Scene(root);
            primaryStage.setScene(scene);
            primaryStage.setTitle("What's The Word - Login");
            primaryStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
