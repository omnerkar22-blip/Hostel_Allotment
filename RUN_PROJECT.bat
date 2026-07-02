@echo off
REM =========================================================
REM Karmveer Hostel Management System - Startup Script
REM Runs both Backend and Frontend servers
REM =========================================================

echo.
echo ==========================================
echo  Karmveer Hostel Management System
echo ==========================================
echo.

REM Check if Java is installed
java -version >nul 2>&1
if errorlevel 1 (
    echo [ERROR] Java is not installed or not in PATH
    echo Please install Java 21+ and add it to PATH
    pause
    exit /b 1
)

REM Check if Python is installed
python --version >nul 2>&1
if errorlevel 1 (
    echo [ERROR] Python is not installed or not in PATH
    echo Please install Python and add it to PATH
    pause
    exit /b 1
)

echo [1/2] Starting Backend Server on http://localhost:8080...
echo.
start cmd /k "cd /d C:\hostel-mongodb\backend && java -jar target/karmveer-hostel-system-1.0.0.jar"

REM Wait for backend to start
timeout /t 5 /nobreak

echo.
echo [2/2] Starting Frontend Server on http://localhost:3000...
echo.
start cmd /k "cd /d C:\hostel-mongodb\frontend && python -m http.server 3000"

timeout /t 3 /nobreak

echo.
echo ==========================================
echo  ✅ Both Servers Started Successfully!
echo ==========================================
echo.
echo Access the application at:
echo   Frontend:  http://localhost:3000
echo   Backend:   http://localhost:8080
echo.
echo Admin Login:
echo   Username: admin1
echo   Password: admin@123
echo.
echo   OR
echo.
echo   Username: admin2
echo   Password: hostel@456
echo.
echo Student Login:
echo   Login ID: KBH2024001
echo   Password: stu@123
echo.
echo ==========================================
echo.

pause
