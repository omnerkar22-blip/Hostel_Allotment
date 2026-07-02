# =========================================================
# Karmveer Hostel Management System - PowerShell Startup Script
# Runs both Backend and Frontend servers
# =========================================================

Write-Host ""
Write-Host "=========================================="
Write-Host " Karmveer Hostel Management System"
Write-Host "==========================================" -ForegroundColor Cyan
Write-Host ""

# Check if Java is installed
try {
    java -version 2>&1 | Out-Null
} catch {
    Write-Host "[ERROR] Java is not installed or not in PATH" -ForegroundColor Red
    Write-Host "Please install Java 21+ and add it to PATH"
    Read-Host "Press Enter to exit"
    exit 1
}

# Check if Python is installed
try {
    python --version 2>&1 | Out-Null
} catch {
    Write-Host "[ERROR] Python is not installed or not in PATH" -ForegroundColor Red
    Write-Host "Please install Python and add it to PATH"
    Read-Host "Press Enter to exit"
    exit 1
}

Write-Host "[1/2] Starting Backend Server on http://localhost:8080..." -ForegroundColor Yellow
Write-Host ""
Start-Process powershell -ArgumentList "cd 'C:\hostel-mongodb\backend'; java -jar target/karmveer-hostel-system-1.0.0.jar; Read-Host 'Press Enter to close...'"

Start-Sleep -Seconds 5

Write-Host ""
Write-Host "[2/2] Starting Frontend Server on http://localhost:3000..." -ForegroundColor Yellow
Write-Host ""
Start-Process powershell -ArgumentList "cd 'C:\hostel-mongodb\frontend'; python -m http.server 3000; Read-Host 'Press Enter to close...'"

Start-Sleep -Seconds 3

Write-Host ""
Write-Host "==========================================" -ForegroundColor Green
Write-Host " ✅ Both Servers Started Successfully!" -ForegroundColor Green
Write-Host "==========================================" -ForegroundColor Green
Write-Host ""
Write-Host "Access the application at:"
Write-Host "  Frontend:  http://localhost:3000" -ForegroundColor Cyan
Write-Host "  Backend:   http://localhost:8080" -ForegroundColor Cyan
Write-Host ""
Write-Host "Admin Login:" -ForegroundColor Yellow
Write-Host "  Username: admin1"
Write-Host "  Password: admin@123"
Write-Host ""
Write-Host "  OR"
Write-Host ""
Write-Host "  Username: admin2"
Write-Host "  Password: hostel@456"
Write-Host ""
Write-Host "Student Login:" -ForegroundColor Yellow
Write-Host "  Login ID: KBH2024001"
Write-Host "  Password: stu@123"
Write-Host ""
Write-Host "=========================================="
Write-Host ""
