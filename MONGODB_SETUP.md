# MongoDB Setup Guide — Karmveer Boys Hostel System

## Step 1: Install MongoDB

### Windows
1. Download from: https://www.mongodb.com/try/download/community
2. Choose: Windows → MSI → Download
3. Run installer → Install as a Service (checkbox ✅)
4. MongoDB starts automatically after install

### Verify installation
```cmd
mongod --version
```

---

## Step 2: Start MongoDB (if not running as service)

```cmd
# Windows — run as Administrator
net start MongoDB

# OR manually start
mongod --dbpath "C:\data\db"
```

---

## Step 3: Connect and verify (optional)

```cmd
mongosh
show dbs
```

---

## Step 4: Run the Backend

```cmd
cd hostel-system\backend
mvn clean install -DskipTests
mvn spring-boot:run
```

### Expected output:
```
==========================================
  Karmveer Boys Hostel - MongoDB Backend
==========================================
[INIT] Seeding 184 rooms into MongoDB...
[SEED] Seeding sample students...
  Registered: Arjun Sharma → KBH20240001
  Registered: Rahul Deshmukh → KBH20240002
  Registered: Vikram Yadav → KBH20240003
  Registered: Amit Kulkarni → KBH20240004
[READY] Backend running at http://localhost:8080
```

---

## Step 5: Open Frontend

Open `frontend/index.html` in your browser.

### Login Credentials
| Role | ID | Password |
|------|----|----------|
| Admin | admin1 | admin@123 |
| Admin | admin2 | hostel@456 |
| Student | KBH20240001 | stu@123 |
| Student | KBH20240002 | stu@456 |
| Student | KBH20240003 | stu@789 |
| Student | KBH20240004 | stu@321 |

---

## Step 6: View Data in MongoDB

```cmd
mongosh
use karmveer_hostel
db.students.find().pretty()
db.rooms.find({status: "occupied"}).pretty()
db.notices.find().pretty()
```

---

## MongoDB Atlas (Cloud - Optional)

1. Go to https://cloud.mongodb.com
2. Create free cluster
3. Get connection string
4. Edit `application.properties`:

```properties
# Comment out local settings:
# spring.data.mongodb.host=localhost
# spring.data.mongodb.port=27017
# spring.data.mongodb.database=karmveer_hostel

# Add Atlas URI:
spring.data.mongodb.uri=mongodb+srv://YOUR_USER:YOUR_PASS@cluster0.xxxxx.mongodb.net/karmveer_hostel?retryWrites=true&w=majority
```

---

## API Endpoints

| Method | URL | Description |
|--------|-----|-------------|
| POST | /api/auth/admin/login | Admin login |
| POST | /api/auth/student/login | Student login |
| GET | /api/admin/students | All students |
| POST | /api/admin/students/register | Register student |
| GET | /api/admin/rooms | All rooms |
| GET | /api/admin/rooms/vacant | Vacant rooms |
| GET | /api/admin/rooms/stats | Occupancy stats |
| POST | /api/admin/rooms/allocate | Allocate room |
| POST | /api/admin/rooms/shift | Shift room |
| POST | /api/admin/students/{id}/payment | Add payment |
| POST | /api/admin/students/{id}/fine | Add fine |
| POST | /api/admin/notifications/all | Notify all students |
| GET | /api/student/{id}/profile | Student profile |
| POST | /api/student/{id}/complaint | File complaint |
| GET | /api/notices | All notices |
| POST | /api/notices | Create notice |
