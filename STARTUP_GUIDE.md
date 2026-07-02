# 🚀 Karmveer Hostel Management System - Permanent Startup Guide

## Quick Start (Automated)

### Windows Batch Script (Windows CMD)
```batch
C:\hostel-mongodb\RUN_PROJECT.bat
```

### PowerShell Script
```powershell
powershell -ExecutionPolicy Bypass -File C:\hostel-mongodb\RUN_PROJECT.ps1
```

---

## Manual Startup (Terminal Commands)

### 1️⃣ Terminal 1 - Start Backend Server

```powershell
cd C:\hostel-mongodb\backend
java -jar target/karmveer-hostel-system-1.0.0.jar
```

**Backend URL:** `http://localhost:8080`

**Expected Output:**
```
==========================================
  Karmveer Boys Hostel - MongoDB Backend
==========================================
[READY] Backend running at http://localhost:8080
[API]   Students: 2
[API]   Rooms:    184
```

---

### 2️⃣ Terminal 2 - Start Frontend Server

```powershell
cd C:\hostel-mongodb\frontend
python -m http.server 3000
```

**Frontend URL:** `http://localhost:3000`

**Expected Output:**
```
Serving HTTP on :: port 3000 (http://[::]:3000/) ...
```

---

## Access URLs

| Component | URL | Purpose |
|-----------|-----|---------|
| **Frontend** | `http://localhost:3000` | User interface |
| **Backend** | `http://localhost:8080` | API server |
| **Dashboard** | `http://localhost:3000/pages/admin-dashboard.html` | Admin dashboard |

---

## Login Credentials

### Admin Login 1
```
Username: admin1
Password: admin@123
Role: Warden
```

### Admin Login 2
```
Username: admin2
Password: hostel@456
Role: Assistant Warden
```

### Student Login 1
```
Login ID: KBH2024001
Password: stu@123
Name: Arjun Sharma
Room: A-101
```

### Student Login 2
```
Login ID: KBH2024002
Password: stu@456
Name: Rahul Deshmukh
Room: B-201
```

---

## Project Structure

```
C:\hostel-mongodb\
├── backend/                          # Spring Boot Backend
│   ├── src/main/java/com/hostel/
│   │   ├── controller/              # API Endpoints
│   │   ├── service/                 # Business Logic
│   │   ├── model/                   # Data Models
│   │   ├── repository/              # MongoDB Repositories
│   │   └── HostelApplication.java   # Main Application
│   ├── target/
│   │   └── karmveer-hostel-system-1.0.0.jar  # Executable JAR
│   └── pom.xml                      # Maven Dependencies
│
├── frontend/                         # Frontend HTML/JS/CSS
│   ├── index.html                   # Login Page
│   ├── pages/
│   │   ├── admin-dashboard.html     # Admin Dashboard
│   │   └── student-dashboard.html   # Student Dashboard
│   ├── js/
│   │   ├── api.js                   # API Helper
│   │   ├── admin.js                 # Admin Dashboard Logic
│   │   ├── student.js               # Student Dashboard Logic
│   │   ├── login.js                 # Login Logic
│   │   └── data.js                  # Constants
│   └── css/
│       ├── dashboard.css
│       └── login.css
│
├── RUN_PROJECT.bat                  # Windows Batch Starter
├── RUN_PROJECT.ps1                  # PowerShell Starter
├── TESTING_GUIDE.md                 # Testing Documentation
└── IMPLEMENTATION_COMPLETE.md       # Implementation Summary
```

---

## Database Information

**MongoDB Atlas:**
- Server: `mongodb+srv://jayesh2005:jayesh2005123@cluster0.qdxqxlu.mongodb.net/`
- Database: `karmveer_hostel`
- Collections:
  - `admins` - Admin credentials
  - `students` - Student records
  - `rooms` - Room inventory
  - `notices` - Notice board

---

## API Endpoints Reference

### Authentication
```
POST /api/auth/admin/login
POST /api/auth/student/login
```

### Admin Dashboard
```
GET  /api/admin/dashboard
```

### Students
```
GET    /api/admin/students
POST   /api/admin/students/register
GET    /api/admin/students/{id}
PUT    /api/admin/students/{id}
PUT    /api/admin/students/{id}/status
POST   /api/admin/students/{id}/checkout
```

### Rooms
```
GET  /api/admin/rooms
GET  /api/admin/rooms/vacant
GET  /api/admin/rooms/stats
GET  /api/admin/rooms/allocation-list
POST /api/admin/rooms/allocate
POST /api/admin/rooms/shift
```

### Deposits & Payments
```
GET  /api/admin/deposits
GET  /api/admin/students/{id}/deposit
POST /api/admin/students/{id}/payment
```

### Fines
```
GET /api/admin/fines
GET /api/admin/students/{id}/fines
POST /api/admin/students/{id}/fine
PUT /api/admin/students/{sid}/fine/{fid}/paid
```

### Accessories
```
POST /api/admin/students/{id}/accessories
DELETE /api/admin/students/{sid}/accessories/{item}
```

### Complaints
```
GET /api/admin/complaints
GET /api/admin/students/{id}/complaints
PUT /api/admin/students/{sid}/complaints/{cid}/resolve
```

### Notices
```
GET /api/notices
POST /api/notices
PUT /api/notices/{id}
DELETE /api/notices/{id}
```

### Notifications
```
POST /api/admin/notifications/all
POST /api/admin/notifications/wing/{wing}
POST /api/admin/notifications/student/{id}
```

---

## Troubleshooting

### Frontend shows "This site can't be reached"
**Solution:** 
```powershell
cd C:\hostel-mongodb\frontend
python -m http.server 3000
```

### Backend fails to connect to MongoDB
**Solution:** Check `application.properties`:
```properties
spring.data.mongodb.uri=mongodb+srv://jayesh2005:jayesh2005123@cluster0.qdxqxlu.mongodb.net/karmveer_hostel
```

### JAR not found error
**Solution:** Build the project first:
```powershell
cd C:\hostel-mongodb\backend
mvn clean package -DskipTests
```

### Port 3000 or 8080 already in use
**Solution:** Use different ports:
```powershell
# Frontend on port 5000
python -m http.server 5000

# Backend on custom port (need to rebuild with -Dserver.port=9090)
```

---

## Features Implemented ✅

- ✅ Dynamic room occupancy display
- ✅ Checkout with fine validation
- ✅ Smart room allocation & shifting
- ✅ Deposit & fees tracking
- ✅ Fines management
- ✅ Accessories tracking
- ✅ Complaints resolution
- ✅ Notice board with priorities
- ✅ Notification system (all/wing/individual)
- ✅ Admin persistence in MongoDB
- ✅ Full CRUD operations

---

## Support

For documentation, see:
- [TESTING_GUIDE.md](./TESTING_GUIDE.md) - Detailed testing instructions
- [IMPLEMENTATION_COMPLETE.md](./IMPLEMENTATION_COMPLETE.md) - Technical implementation details

---

**System Status:** ✅ **PRODUCTION READY**
