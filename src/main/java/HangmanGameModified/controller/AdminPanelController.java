package HangmanGameModified.AdminPanel.controller;

import HangmanGameModified.HomeScreen.controller.HomeScreenController;
import HangmanGameModified.client.GameClient;
import WhatsTheWord.GameConfig;
import WhatsTheWord.PlayerStats;
import javafx.application.Platform;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.util.StringConverter;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.Date;

public class AdminPanelController {
    // User Management Tab
    @FXML private TextField userSearchField;
    @FXML private TableView<User> usersTable;
    @FXML private TableColumn<User, Integer> userIdColumn;
    @FXML private TableColumn<User, String> usernameColumn;
    @FXML private TableColumn<User, Boolean> isAdminColumn;
    @FXML private TableColumn<User, String> createdAtColumn;
    @FXML private Button createUserButton;
    @FXML private Button editUserButton;
    @FXML private Button deleteUserButton;
    @FXML private Button searchButton;

    // Word Management Tab
    @FXML private TextField wordSearchField;
    @FXML private TextField newWordField;
    @FXML private TableView<Word> wordsTable;
    @FXML private TableColumn<Word, Integer> wordIdColumn;
    @FXML private TableColumn<Word, String> wordColumn;
    @FXML private TableColumn<Word, String> addedByColumn;
    @FXML private TableColumn<Word, String> wordCreatedAtColumn;
    @FXML private Button addWordButton;
    @FXML private Button deleteWordButton;
    @FXML private Button searchWordButton;

    // Game Configuration Tab
    @FXML private Slider waitingTimeSlider;
    @FXML private Slider roundDurationSlider;
    @FXML private Slider maxAttemptsSlider;
    @FXML private Label configStatusLabel;
    @FXML private Button saveConfigButton;
    
    // Navigation
    @FXML private Button backButton;

    private GameClient client;
    private Stage primaryStage;
    
    // Data models for tables
    private static class User {
        private final int id;
        private final String username;
        private final boolean isAdmin;
        private final Date createdAt;
        
        public User(int id, String username, boolean isAdmin, Date createdAt) {
            this.id = id;
            this.username = username;
            this.isAdmin = isAdmin;
            this.createdAt = createdAt;
        }
    }
    
    private static class Word {
        private final int id;
        private final String word;
        private final String addedBy;
        private final Date createdAt;
        
        public Word(int id, String word, String addedBy, Date createdAt) {
            this.id = id;
            this.word = word;
            this.addedBy = addedBy;
            this.createdAt = createdAt;
        }
    }
    
    public void initialize(Stage primaryStage, GameClient client) {
        this.primaryStage = primaryStage;
        this.client = client;
        
        // Setup table columns for Users
        userIdColumn.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().id).asObject());
        usernameColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().username));
        isAdminColumn.setCellValueFactory(data -> new SimpleBooleanProperty(data.getValue().isAdmin));
        createdAtColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().createdAt.toString()));
        
        // Setup table columns for Words
        wordIdColumn.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().id).asObject());
        wordColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().word));
        addedByColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().addedBy));
        wordCreatedAtColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().createdAt.toString()));
        
        // Setup sliders for Game Configuration
        waitingTimeSlider.setLabelFormatter(new StringConverter<Double>() {
            @Override
            public String toString(Double value) {
                return String.valueOf(value.intValue());
            }
            
            @Override
            public Double fromString(String string) {
                return Double.valueOf(string);
            }
        });
        
        roundDurationSlider.setLabelFormatter(new StringConverter<Double>() {
            @Override
            public String toString(Double value) {
                return String.valueOf(value.intValue());
            }
            
            @Override
            public Double fromString(String string) {
                return Double.valueOf(string);
            }
        });
        
        maxAttemptsSlider.setLabelFormatter(new StringConverter<Double>() {
            @Override
            public String toString(Double value) {
                return String.valueOf(value.intValue());
            }
            
            @Override
            public Double fromString(String string) {
                return Double.valueOf(string);
            }
        });
        
        // Load initial data
        loadUsers();
        loadWords();
        loadGameConfig();
    }
    
    private void loadUsers() {
        // This would call the AdminOperations.getUsers() in a real implementation
        // For now, let's add some dummy data
        User admin = new User(1, "admin", true, new Date());
        User player1 = new User(2, "player1", false, new Date());
        User player2 = new User(3, "player2", false, new Date());
        
        usersTable.setItems(FXCollections.observableArrayList(admin, player1, player2));
    }
    
    private void loadWords() {
        // This would call the AdminOperations.getWords() in a real implementation
        // For now, let's add some dummy data
        Word word1 = new Word(1, "programming", "admin", new Date());
        Word word2 = new Word(2, "java", "admin", new Date());
        Word word3 = new Word(3, "corba", "admin", new Date());
        
        wordsTable.setItems(FXCollections.observableArrayList(word1, word2, word3));
    }
    
    private void loadGameConfig() {
        try {
            // Use a hardcoded default configuration for now
            // In a real implementation, this would come from the server
            waitingTimeSlider.setValue(10);
            roundDurationSlider.setValue(30);
            maxAttemptsSlider.setValue(5);
        } catch (Exception e) {
            showAlert("Error", "Failed to load game configuration: " + e.getMessage());
        }
    }
    
    @FXML
    private void handleUserSearch(ActionEvent event) {
        String searchTerm = userSearchField.getText().trim();
        if (searchTerm.isEmpty()) {
            loadUsers();
        } else {
            // Filter users based on search term
            // In a real implementation, this would call the server
            // For now we'll just filter the current list
            usersTable.getItems().removeIf(user -> !user.username.contains(searchTerm));
        }
    }
    
    @FXML
    private void handleWordSearch(ActionEvent event) {
        String searchTerm = wordSearchField.getText().trim();
        if (searchTerm.isEmpty()) {
            loadWords();
        } else {
            // Filter words based on search term
            // In a real implementation, this would call the server
            wordsTable.getItems().removeIf(word -> !word.word.contains(searchTerm));
        }
    }
    
    @FXML
    private void handleCreateUser(ActionEvent event) {
        showAlert("Create User", "This feature would create a new user");
        // In a real implementation, this would open a dialog to enter user details
    }
    
    @FXML
    private void handleEditUser(ActionEvent event) {
        User selectedUser = usersTable.getSelectionModel().getSelectedItem();
        if (selectedUser == null) {
            showAlert("Edit User", "Please select a user to edit");
            return;
        }
        
        showAlert("Edit User", "This feature would edit user: " + selectedUser.username);
        // In a real implementation, this would open a dialog with user details
    }
    
    @FXML
    private void handleDeleteUser(ActionEvent event) {
        User selectedUser = usersTable.getSelectionModel().getSelectedItem();
        if (selectedUser == null) {
            showAlert("Delete User", "Please select a user to delete");
            return;
        }
        
        showAlert("Delete User", "This feature would delete user: " + selectedUser.username);
        // In a real implementation, this would call the server to delete the user
    }
    
    @FXML
    private void handleAddWord(ActionEvent event) {
        String newWord = newWordField.getText().trim();
        if (newWord.isEmpty()) {
            showAlert("Add Word", "Please enter a word");
            return;
        }
        
        // Add word to the table
        Word word = new Word(wordsTable.getItems().size() + 1, newWord, client.getCurrentUser(), new Date());
        wordsTable.getItems().add(word);
        
        // Clear the input field
        newWordField.clear();
        
        showAlert("Add Word", "Word added: " + newWord);
        // In a real implementation, this would call the server to add the word
    }
    
    @FXML
    private void handleDeleteWord(ActionEvent event) {
        Word selectedWord = wordsTable.getSelectionModel().getSelectedItem();
        if (selectedWord == null) {
            showAlert("Delete Word", "Please select a word to delete");
            return;
        }
        
        // Remove word from the table
        wordsTable.getItems().remove(selectedWord);
        
        showAlert("Delete Word", "Word deleted: " + selectedWord.word);
        // In a real implementation, this would call the server to delete the word
    }
    
    @FXML
    private void handleSaveConfig(ActionEvent event) {
        int waitingTime = (int) waitingTimeSlider.getValue();
        int roundDuration = (int) roundDurationSlider.getValue();
        int maxAttempts = (int) maxAttemptsSlider.getValue();
        
        // Update game configuration
        GameConfig newConfig = new GameConfig(waitingTime, roundDuration);
        // In a real implementation, this would call the server to update the config
        
        configStatusLabel.setText("Configuration saved!");
        
        showAlert("Save Configuration", "Game configuration updated:\n" +
                "Waiting Time: " + waitingTime + " seconds\n" +
                "Round Duration: " + roundDuration + " seconds\n" +
                "Max Attempts: " + maxAttempts);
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
    
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
} 