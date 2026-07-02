# ⚡ Quick Reference - Permanent Commands

## 🚀 ONE-COMMAND STARTUP (Choose One)

### Option 1: Windows Batch (Double-click)
```
C:\hostel-mongodb\RUN_PROJECT.bat
```

### Option 2: PowerShell (Copy & Paste)
```powershell
powershell -ExecutionPolicy Bypass -File C:\hostel-mongodb\RUN_PROJECT.ps1
```

---

## 📋 Manual Commands (Open 2 Terminals)

### Terminal 1 - BACKEND (Port 8080)
```
cd C:\hostel-mongodb\backend
java -jar target/karmveer-hostel-system-1.0.0.jar
```
✅ Open: **http://localhost:8080**

### Terminal 2 - FRONTEND (Port 3000)
```
cd C:\hostel-mongodb\frontend
python -m http.server 3000
```
✅ Open: **http://localhost:3000**

---

## 🔐 Login Information (Copy-Paste)

### Admin #1
```
Username: admin1
Password: admin@123
```

### Admin #2
```
Username: admin2
Password: hostel@456
```

### Student #1
```
Login ID: KBH2024001
Password: stu@123
```

### Student #2
```
Login ID: KBH2024002
Password: stu@456
```

---

## 🌐 All URLs

| Link | Purpose |
|------|---------|
| http://localhost:3000 | Main Frontend |
| http://localhost:8080 | Backend API |
| http://localhost:3000/pages/admin-dashboard.html | Admin Dashboard |
| http://localhost:3000/pages/student-dashboard.html | Student Dashboard |

---

## 🛠️ Rebuild (If needed)

### Clean Build
```
cd C:\hostel-mongodb\backend
mvn clean package -DskipTests
```

---

## ✨ All Features

✅ Room Occupancy Display  
✅ Checkout with Fine Validation  
✅ Room Allocation & Shifting  
✅ Deposit & Payment Tracking  
✅ Fines Management  
✅ Accessories Tracking  
✅ Complaints Resolution  
✅ Notice Board  
✅ Notifications (All/Wing/Individual)  
✅ MongoDB Persistence  

---

## ⚙️ Technology Stack

- **Backend:** Java 21 + Spring Boot 3.2.0 + MongoDB
- **Frontend:** HTML5 + CSS3 + JavaScript
- **Database:** MongoDB Atlas (Cloud)
- **API:** RESTful Web Services

---

**Ready to go? → http://localhost:3000** 🚀
