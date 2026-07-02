@echo off
REM =========================================================
REM Simple Starter - Just Backend + Frontend
REM Run this file directly (double-click)
REM =========================================================

setlocal enabledelayedexpansion

cls
echo.
echo =========================================================
echo      KARMVEER HOSTEL MANAGEMENT SYSTEM - STARTER
echo =========================================================
echo.
echo Checking requirements...
echo.

REM Check Java
java -version >nul 2>&1
if errorlevel 1 (
    echo [X] Java NOT found. Install Java 21+ first.
    pause
    exit /b 1
)
echo [OK] Java found

REM Check Python
python --version >nul 2>&1
if errorlevel 1 (
    echo [X] Python NOT found. Install Python first.
    pause
    exit /b 1
)
echo [OK] Python found

echo.
echo =========================================================
echo          STARTING SERVERS...
echo =========================================================
echo.

echo Starting Backend on port 8080...
start "BACKEND - Karmveer Hostel" cmd /k "cd /d C:\hostel-mongodb\backend && java -jar target/karmveer-hostel-system-1.0.0.jar"

timeout /t 5 /nobreak

echo Starting Frontend on port 3000...
start "FRONTEND - Karmveer Hostel" cmd /k "cd /d C:\hostel-mongodb\frontend && python -m http.server 3000"

timeout /t 3 /nobreak

cls
echo.
echo =========================================================
echo           ✓ SERVERS STARTED SUCCESSFULLY!
echo =========================================================
echo.
echo Open these URLs in your browser:
echo.
echo   FRONTEND:  http://localhost:3000
echo   BACKEND:   http://localhost:8080
echo.
echo =========================================================
echo            LOGIN CREDENTIALS
echo =========================================================
echo.
echo ADMIN (Choose one):
echo   Username: admin1     Password: admin@123
echo   Username: admin2     Password: hostel@456
echo.
echo STUDENT (Choose one):
echo   Login ID: KBH2024001 Password: stu@123
echo   Login ID: KBH2024002 Password: stu@456
echo.
echo =========================================================
echo.
echo Two new terminal windows have opened above.
echo Close them to stop the servers.
echo.
pause
