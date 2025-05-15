@echo off
REM Clear the screen
cls

REM Start the game client
echo =============================================
echo Starting What's The Word Game Client
echo =============================================

REM Define Java 8 paths - adjust these paths if Java 8 is installed elsewhere
set JAVA8_PATH=C:\Program Files\Java\jdk1.8.0_202\bin\java.exe
set PATH_TO_FX=C:\Program Files\Java\jdk1.8.0_202\jre\lib\ext\jfxrt.jar

echo Using Java 8 from: %JAVA8_PATH%
echo Using JavaFX from: %PATH_TO_FX%

REM Check if Java 8 path exists
if not exist "%JAVA8_PATH%" (
    echo ERROR: Java 8 not found at %JAVA8_PATH%
    echo Please install Java 8 JDK from: https://www.oracle.com/java/technologies/javase/javase8-archive-downloads.html
    echo Then adjust the JAVA8_PATH in this script.
    goto end
)

REM Check if JavaFX exists
if not exist "%PATH_TO_FX%" (
    echo ERROR: JavaFX not found at %PATH_TO_FX%
    echo Please install Java 8 JDK with JavaFX included.
    goto end
)

REM Check if target jar exists
if not exist "%~dp0../../../../target/WhatsTheWordGame-1.0-SNAPSHOT.jar" (
    echo ERROR: Game JAR file not found!
    echo Please build the project with Maven first:
    echo mvn clean package
    goto end
)

REM Check if policy file exists
if not exist "%~dp0java.policy" (
    echo Creating default java.policy file...
    echo // Standard extensions get all permissions by default > "%~dp0java.policy"
    echo grant codeBase "file:${{java.ext.dirs}}/*" { >> "%~dp0java.policy"
    echo     permission java.security.AllPermission; >> "%~dp0java.policy"
    echo }; >> "%~dp0java.policy"
    echo. >> "%~dp0java.policy"
    echo // Give CORBA implementation full permissions >> "%~dp0java.policy"
    echo grant { >> "%~dp0java.policy"
    echo     permission java.security.AllPermission; >> "%~dp0java.policy"
    echo }; >> "%~dp0java.policy"
    echo Created policy file: %~dp0java.policy
)

REM Prepare CORBA arguments
set CORBA_ARGS=-ORBInitialPort 1050 -ORBInitialHost localhost

REM Run with full debugging
echo Running client with arguments: %CORBA_ARGS%
set JAVA_OPTS=-Djava.security.policy=%~dp0java.policy

REM Check if ORBD is running
netstat -ano | find "1050" > nul
if errorlevel 1 (
    echo WARNING: ORBD service doesn't appear to be running on port 1050.
    echo Make sure to start the server first using the start_server.bat script.
)

REM Run the client with Java 8
echo =============================================
echo Launching client application...
echo =============================================
"%JAVA8_PATH%" %JAVA_OPTS% -cp "%~dp0../../../../target/WhatsTheWordGame-1.0-SNAPSHOT.jar;%~dp0../../../../target/lib/*;%PATH_TO_FX%" HangmanGameModified.WhatsTheWordGame %CORBA_ARGS%

if errorlevel 1 (
    echo ERROR: Client failed to start! Error code: %errorlevel%
    echo Check that Java 8 with JavaFX is properly installed and the server is running.
) else (
    echo Client has exited normally.
)

:end
REM Pause to keep the window open in case of errors
echo.
echo Press any key to close this window...
pause > nul