@echo off
REM Clear the screen
cls

REM Kill any existing ORBD process
taskkill /F /IM orbd.exe /T 2>nul

REM Define Java 8 paths - adjust these paths if Java 8 is installed elsewhere
set JAVA8_PATH=C:\Program Files\Java\jdk1.8.0_202\bin
set JAVA8_JAVA=%JAVA8_PATH%\java.exe
set JAVA8_ORBD=%JAVA8_PATH%\orbd.exe

echo Using Java 8 from: %JAVA8_PATH%

REM Check if Java 8 path exists
if not exist "%JAVA8_JAVA%" (
    echo ERROR: Java 8 not found at %JAVA8_JAVA%
    echo Please install Java 8 JDK from: https://www.oracle.com/java/technologies/javase/javase8-archive-downloads.html
    echo Then adjust the JAVA8_PATH in this script.
    goto end
)

REM Start the CORBA naming service
echo Starting ORBD naming service...
start "ORBD Service" "%JAVA8_ORBD%" -ORBInitialPort 1050

REM Wait for the naming service to start
echo Waiting for naming service to start...
timeout /t 10 /nobreak

REM Copy words.txt to ensure the server can find it
echo Copying words.txt to target classes directory...
copy /Y %~dp0..\words.txt %~dp0..\..\..\..\target\classes\words.txt > nul
if errorlevel 1 (
    echo ERROR: Failed to copy words.txt to target directory
) else (
    echo words.txt copied successfully
)

REM Prepare proper arguments array for CORBA
set CORBA_ARGS=-ORBInitialPort 1050 -ORBInitialHost localhost

REM Run with full debugging information
echo Running server with arguments: %CORBA_ARGS%
set JAVA_OPTS=-Djava.security.policy=%~dp0java.policy

REM Start the game server with arguments
echo Starting game server...
"%JAVA8_JAVA%" %JAVA_OPTS% -cp "%~dp0../../../../target/WhatsTheWordGame-1.0-SNAPSHOT.jar;%~dp0../../../../target/lib/*" HangmanGameModified.server.GameServer %CORBA_ARGS%

:end 