@echo off
REM Test connection to CORBA server
echo Testing connection to game server...

REM Define Java 8 path - adjust this path if Java 8 is installed elsewhere
set JAVA8_PATH=C:\Program Files\Java\jdk1.8.0_202\bin\java.exe
set PATH_TO_FX=C:\Program Files\Java\jdk1.8.0_202\jre\lib\ext\jfxrt.jar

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

REM Prepare CORBA arguments
set CORBA_ARGS=-ORBInitialPort 1050 -ORBInitialHost localhost

REM Run the test client with debugging info
echo Running test client with main class...
"%JAVA8_PATH%" -Djava.security.policy=java.policy -cp "%~dp0../../../../target/WhatsTheWordGame-1.0-SNAPSHOT.jar;%~dp0../../../../target/lib/*;%PATH_TO_FX%" HangmanGameModified.WhatsTheWordGame %CORBA_ARGS%

if errorlevel 1 (
    echo ERROR: Test client failed to connect! Error code: %errorlevel%
    echo Make sure the server is running.
) else (
    echo Client test completed. If no errors appeared, the connection was successful.
)

:end
echo.
echo Press any key to close this window...
pause > nul 