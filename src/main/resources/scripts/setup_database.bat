@echo off
REM Setup the database with proper schema and initial data
echo Setting up the database for "What's The Word" game...

REM Define Java 8 path - adjust this path if Java 8 is installed elsewhere
set JAVA8_PATH=C:\Program Files\Java\jdk1.8.0_202\bin\java.exe

REM Path to MySQL executable in XAMPP
set MYSQL_PATH=C:\xampp\mysql\bin
set DB_USER=root
set DB_PASS=
set DB_NAME=whats_the_word_game
set SCHEMA_PATH=%~dp0..\database\schema.sql

echo Using schema file: %SCHEMA_PATH%
echo Using Java 8 from: %JAVA8_PATH%

REM Check if Java 8 path exists
if not exist "%JAVA8_PATH%" (
    echo ERROR: Java 8 not found at %JAVA8_PATH%
    echo Please install Java 8 JDK from: https://www.oracle.com/java/technologies/javase/javase8-archive-downloads.html
    echo Then adjust the JAVA8_PATH in this script.
    goto end
)

REM Create database and import schema
echo Creating database and importing schema...
"%MYSQL_PATH%\mysql" -u %DB_USER% --password=%DB_PASS% < "%SCHEMA_PATH%"

REM Check if the database was created successfully
if %errorlevel% neq 0 (
    echo ERROR: Failed to create database and import schema!
    echo Make sure XAMPP is running and MySQL server is started.
    echo Also check that the path to MySQL is correct: %MYSQL_PATH%
    goto end
) else (
    echo Database setup completed successfully!
)

REM Initialize the database with properly hashed passwords
echo Initializing database with user accounts...
"%JAVA8_PATH%" -cp "%~dp0../../../../target/WhatsTheWordGame-1.0-SNAPSHOT.jar;%~dp0../../../../target/lib/*" HangmanGameModified.utils.DatabaseInitializer

if %errorlevel% neq 0 (
    echo ERROR: Failed to initialize database with user accounts!
) else (
    echo User accounts initialized successfully!
    echo You can now log in with these accounts:
    echo   Admin: username = "admin", password = "admin123"
    echo   Players: username = "player1", password = "player1" (similarly for player2, player3, player4)
)

:end
echo.
echo Press any key to close this window...
pause > nul 