@echo off
rem Build a debug APK using the JDK that came with the project tools
set "JAVA_HOME=%USERPROFILE%\dev-tools\jdk17"
set "PATH=%JAVA_HOME%\bin;%PATH%"
cd /d "%~dp0.."
call gradlew.bat assembleDebug
if errorlevel 1 (
  echo.
  echo BUILD FAILED - copy the error above and send it to Claude
  pause
  exit /b 1
)
copy /Y "app\build\outputs\apk\debug\app-debug.apk" "deliverables\qawam-debug.apk" >nul
echo.
echo DONE: deliverables\qawam-debug.apk
pause
