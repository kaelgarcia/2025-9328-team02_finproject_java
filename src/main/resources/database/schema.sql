-- Create the database
CREATE DATABASE IF NOT EXISTS whats_the_word_game;
USE whats_the_word_game;

-- Create users table
CREATE TABLE IF NOT EXISTS users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,  -- Will store hashed passwords
    is_admin BOOLEAN DEFAULT FALSE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create game_sessions table
CREATE TABLE IF NOT EXISTS game_sessions (
    id INT PRIMARY KEY AUTO_INCREMENT,
    start_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    end_time TIMESTAMP NULL,
    winner_id INT,
    FOREIGN KEY (winner_id) REFERENCES users(id)
);

-- Create player_games table (tracks players in each game)
CREATE TABLE IF NOT EXISTS player_games (
    id INT PRIMARY KEY AUTO_INCREMENT,
    game_session_id INT,
    player_id INT,
    score INT DEFAULT 0,
    FOREIGN KEY (game_session_id) REFERENCES game_sessions(id),
    FOREIGN KEY (player_id) REFERENCES users(id)
);

-- Create game_rounds table
CREATE TABLE IF NOT EXISTS game_rounds (
    id INT PRIMARY KEY AUTO_INCREMENT,
    game_session_id INT,
    word VARCHAR(50) NOT NULL,
    round_number INT NOT NULL,
    winner_id INT NULL,
    start_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    end_time TIMESTAMP NULL,
    FOREIGN KEY (game_session_id) REFERENCES game_sessions(id),
    FOREIGN KEY (winner_id) REFERENCES users(id)
);

-- Create game_config table
CREATE TABLE IF NOT EXISTS game_config (
    id INT PRIMARY KEY AUTO_INCREMENT,
    waiting_time_seconds INT DEFAULT 10,
    round_duration_seconds INT DEFAULT 30,
    last_updated TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Create player_statistics table
CREATE TABLE IF NOT EXISTS player_statistics (
    player_id INT PRIMARY KEY,
    total_games INT DEFAULT 0,
    total_wins INT DEFAULT 0,
    total_rounds_won INT DEFAULT 0,
    last_game_date TIMESTAMP NULL,
    FOREIGN KEY (player_id) REFERENCES users(id)
);

-- Insert default admin user (password: admin123)
INSERT INTO users (username, password, is_admin) 
VALUES ('admin', 'hashed_password_for_admin123', TRUE);

-- Insert default player accounts
INSERT INTO users (username, password, is_admin)
VALUES 
    ('player1', 'hashed_password_for_player1', FALSE),
    ('player2', 'hashed_password_for_player2', FALSE),
    ('player3', 'hashed_password_for_player3', FALSE),
    ('player4', 'hashed_password_for_player4', FALSE);

-- Initialize player statistics for all users
INSERT INTO player_statistics (player_id, total_games, total_wins, total_rounds_won)
SELECT id, 0, 0, 0 FROM users;

-- Insert default game configuration
INSERT INTO game_config (waiting_time_seconds, round_duration_seconds)
VALUES (90, 30); 