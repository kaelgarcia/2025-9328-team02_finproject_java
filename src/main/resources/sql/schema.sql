-- Drop and recreate database
DROP DATABASE IF EXISTS whats_the_word_game;
CREATE DATABASE whats_the_word_game;
USE whats_the_word_game;

-- Users table to store player and admin accounts
CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    is_admin BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Game statistics table for player records
CREATE TABLE player_statistics (
    id INT AUTO_INCREMENT PRIMARY KEY,
    player_id INT NOT NULL,
    total_wins INT DEFAULT 0,
    total_games INT DEFAULT 0,
    best_time INT DEFAULT NULL, -- Best time in seconds
    FOREIGN KEY (player_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Game configuration table for admin settings
CREATE TABLE game_config (
    id INT AUTO_INCREMENT PRIMARY KEY,
    waiting_time_seconds INT DEFAULT 10,
    round_duration_seconds INT DEFAULT 30,
    max_attempts INT DEFAULT 5
);

-- Words table for storing all possible words
CREATE TABLE words (
    id INT AUTO_INCREMENT PRIMARY KEY,
    word VARCHAR(100) NOT NULL UNIQUE,
    added_by VARCHAR(50),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Game lobbies table for active game sessions
CREATE TABLE game_lobbies (
    id VARCHAR(36) PRIMARY KEY, -- UUID
    name VARCHAR(100),
    created_by INT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (created_by) REFERENCES users(id)
);

-- Game rounds table to track rounds in a game
CREATE TABLE game_rounds (
    id INT AUTO_INCREMENT PRIMARY KEY,
    game_id VARCHAR(36) NOT NULL,
    round_number INT NOT NULL,
    word_id INT NOT NULL,
    winner_id INT NULL,
    completion_time INT NULL, -- Time in seconds
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (game_id) REFERENCES game_lobbies(id) ON DELETE CASCADE,
    FOREIGN KEY (word_id) REFERENCES words(id),
    FOREIGN KEY (winner_id) REFERENCES users(id)
);

-- Player guesses within a round
CREATE TABLE player_guesses (
    id INT AUTO_INCREMENT PRIMARY KEY,
    round_id INT NOT NULL,
    player_id INT NOT NULL,
    letter CHAR(1) NOT NULL,
    is_correct BOOLEAN NOT NULL,
    guess_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (round_id) REFERENCES game_rounds(id) ON DELETE CASCADE,
    FOREIGN KEY (player_id) REFERENCES users(id)
);

-- Player participation in games
CREATE TABLE player_games (
    id INT AUTO_INCREMENT PRIMARY KEY,
    game_id VARCHAR(36) NOT NULL,
    player_id INT NOT NULL,
    joined_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    left_at TIMESTAMP NULL,
    FOREIGN KEY (game_id) REFERENCES game_lobbies(id) ON DELETE CASCADE,
    FOREIGN KEY (player_id) REFERENCES users(id)
);

-- Insert default admin user
INSERT INTO users (username, password, is_admin) VALUES 
('admin', '$2a$10$yM0tqU9Jl7jyqK.egNnrD.EE6/J6ZDVCsTxoCJcTzjkQhZP8vqJFe', true); -- password: admin

-- Insert default game configuration
INSERT INTO game_config (waiting_time_seconds, round_duration_seconds, max_attempts) 
VALUES (90, 30, 5);

-- Import words from words.txt into the database
-- This will be handled by the Java application at startup 