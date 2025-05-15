@echo off
REM Database initialization script

echo =============================================
echo Initializing What's The Word Game Database
echo =============================================

REM Check if MySQL is installed and in PATH
mysql --version > nul 2>&1
if errorlevel 1 (
    echo ERROR: MySQL is not found in PATH
    echo Please install MySQL Server and make sure mysql.exe is in your PATH
    echo You can download MySQL from: https://dev.mysql.com/downloads/
    goto end
)

REM Define variables
set DB_NAME=whats_the_word_game
set DB_USER=root
set DB_PASS=
set SQL_FILE=%~dp0..\sql\schema.sql

REM Check if SQL file exists
if not exist "%SQL_FILE%" (
    echo ERROR: SQL schema file not found at %SQL_FILE%
    goto end
)

echo Using SQL file: %SQL_FILE%

REM Drop and recreate database
echo Creating database %DB_NAME%...
mysql -u%DB_USER% -p%DB_PASS% -e "DROP DATABASE IF EXISTS %DB_NAME%; CREATE DATABASE %DB_NAME%;"
if errorlevel 1 (
    echo ERROR: Failed to create database. Check your MySQL connection.
    goto end
)

REM Import schema
echo Importing database schema...
mysql -u%DB_USER% -p%DB_PASS% %DB_NAME% < "%SQL_FILE%"
if errorlevel 1 (
    echo ERROR: Failed to import schema.
    goto end
)

echo =============================================
echo Database initialized successfully!
echo =============================================

:end
echo.
echo Press any key to close this window...
pause > nul

REM Initialize the database with hashed passwords
java -cp "../../../target/WhatsTheWordGame-1.0-SNAPSHOT.jar;../../../target/lib/*" HangmanGameModified.utils.DatabaseInitializer 