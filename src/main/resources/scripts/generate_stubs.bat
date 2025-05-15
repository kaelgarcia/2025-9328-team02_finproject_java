@echo off
REM Generate CORBA stubs from IDL file
echo Generating CORBA stubs...

REM Get the absolute path of the workspace
set "WORKSPACE_DIR=%~dp0..\..\..\.."

REM Generate the stubs
idlj -fall -td "%WORKSPACE_DIR%\src\main\java" "%WORKSPACE_DIR%\src\main\idl\WhatsTheWord.idl"

echo Done generating stubs. 