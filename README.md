# 🏠 Karmveer Boys Hostel — Dynamic Room Allocation System

A complete, professional web-based **Hostel Management System** with smart room allocation logic, built with:

- **Frontend:** HTML5, CSS3, JavaScript (Vanilla — no framework needed)
- **Backend:** Java (Spring Boot)
- **Storage:** localStorage (frontend demo) + H2/MySQL (backend)

---

## 🗂️ Project Structure

```
hostel-system/
├── frontend/
│   ├── index.html                    ← Login page (Admin & Student)
│   ├── css/
│   │   ├── login.css                 ← Login page styles
│   │   └── dashboard.css             ← Shared dashboard styles
│   ├── js/
│   │   ├── data.js                   ← Central data store & helpers
│   │   ├── login.js                  ← Login logic
│   │   ├── admin.js                  ← Admin dashboard logic
│   │   └── student.js                ← Student dashboard logic
│   └── pages/
│       ├── admin-dashboard.html      ← Admin panel
│       └── student-dashboard.html    ← Student portal
│
└── backend/
    ├── pom.xml                       ← Maven dependencies
    └── src/main/java/com/hostel/
        ├── HostelApplication.java    ← Main entry point
        ├── model/
        │   ├── Student.java
        │   ├── Room.java
        │   └── Models.java           ← Deposit, Fine, Complaint, Notification, Admin, Notice
        ├── repository/
        │   └── Repositories.java     ← StudentRepository, RoomRepository
        ├── service/
        │   ├── StudentService.java   ← All student operations
        │   └── RoomAllocationService.java ← Smart allocation logic
        └── controller/
            ├── AuthController.java   ← Login APIs
            └── Controllers.java      ← Admin & Student REST APIs
```

---

## 🚀 Quick Start (Frontend Only — No Backend Needed for Demo)

1. Open `frontend/index.html` in any browser
2. Login with demo credentials below

> The frontend uses `localStorage` as a database — no server needed for demo!

---

## 🔑 Demo Login Credentials

### Admin
| Username | Password  | Role             |
|----------|-----------|------------------|
| admin1   | admin@123 | Warden           |
| admin2   | hostel@456| Assistant Warden |

### Students
| Login ID    | Password | Name           | Room  |
|-------------|----------|----------------|-------|
| KBH2024001  | stu@123  | Arjun Sharma   | A-101 |
| KBH2024002  | stu@456  | Rahul Deshmukh | B-201 |
| KBH2024003  | stu@789  | Vikram Yadav   | C-301 |
| KBH2024004  | stu@321  | Amit Kulkarni  | D-401 |

---

## 🏗️ Hostel Structure

| Wing | Rooms/Floor | Total Rooms |
|------|-------------|-------------|
| A    | 12          | 48          |
| B    | 11          | 44          |
| C    | 11          | 44          |
| D    | 12          | 48          |
| **Total** | — | **184 rooms** |

### Room Numbering
```
Format: WING-FLOORPREFIX+ROOMNUM(2-digit)

Ground Floor: 101–112 (A,D) or 101–111 (B,C)
1st Floor:    201–212 (A,D) or 201–211 (B,C)
2nd Floor:    301–312 (A,D) or 301–311 (B,C)
3rd Floor:    401–412 (A,D) or 401–411 (B,C)

Examples:
  A-101 = A Wing, Ground Floor, Room 1
  B-303 = B Wing, 2nd Floor, Room 3
  D-412 = D Wing, 3rd Floor, Room 12
```

---

## 🤖 Smart Allocation Logic

The system allocates rooms using this priority order:

1. **Manual override** — Admin specifies exact room
2. **Wing + Floor match** — Preferred wing and preferred floor
3. **Wing only match** — Preferred wing, any available floor
4. **Floor only match** — Any wing on preferred floor
5. **First available** — Fallback to any vacant room

---

## 👑 Admin Features

| Feature | Description |
|---------|-------------|
| 📊 Dashboard | Stats, occupancy, quick actions |
| 👥 Student Management | Register, edit, block, checkout |
| 🏠 Room Allocation | Smart + manual allocation |
| 🗺️ Room Map | Wing/floor visual grid view |
| 💰 Deposits & Payments | Track fees, add payments |
| ⚠️ Fines | Add, track, mark paid |
| 📦 Accessories | Issue & track hostel items |
| 🔧 Complaints | View & resolve maintenance requests |
| 📢 Notice Board | Post announcements |
| 🔔 Notifications | Send to all / wing / individual student |
| 🔍 Search | Search students by name, ID, room, wing |

---

## 🎓 Student Features

| Feature | Description |
|---------|-------------|
| 📊 Dashboard | Personal overview with stats |
| 👤 Profile | View full personal details |
| 🏠 Room Details | Room, wing, floor information |
| 💰 Deposit & Dues | Payment status with progress bar |
| ⚠️ Fines | View active fines |
| 📦 Accessories | View issued items |
| 🔔 Notifications | Real-time alerts with bell icon |
| 📢 Notices | Hostel announcements |
| 🔧 Complaints | File & track maintenance requests |
| 🔐 Change Password | Update login credentials |

---

## 🔔 Notification System

- Bell icon in topbar with unread count badge
- Dropdown showing latest 6 notifications
- Unread notifications highlighted with gold border
- Types: Fee, Fine, Maintenance, Announcement, General
- Mark individual or all as read
- Admin can send to: All / Wing / Individual student

---

## 🖥️ Running the Backend (Spring Boot)

```bash
cd backend
mvn spring-boot:run
```

API Base URL: `http://localhost:8080/api`

### Key API Endpoints

```
POST /api/auth/admin/login          — Admin login
POST /api/auth/student/login        — Student login

GET  /api/admin/dashboard           — Dashboard stats
GET  /api/admin/students            — All students
POST /api/admin/students/register   — Register student
POST /api/admin/rooms/allocate      — Allocate room
POST /api/admin/rooms/shift         — Shift room
GET  /api/admin/rooms/stats         — Occupancy stats
POST /api/admin/students/{id}/payment — Add payment
POST /api/admin/students/{id}/fine  — Add fine
POST /api/admin/notifications/all   — Notify all students

GET  /api/student/{id}/profile      — Student profile
PUT  /api/student/{id}/password     — Change password
POST /api/student/{id}/complaint    — File complaint
```

---

## 🎨 UI Highlights

- **Professional dark navy sidebar** with gold accents
- **Responsive design** for mobile/tablet/desktop
- **Animated welcome banner** with date display
- **Room map** with color-coded vacancy grid
- **Progress bars** for payment tracking
- **Toast notifications** for feedback
- **Modal popups** for all forms
- **Dropdown menus** with smooth animations
- **Profile icon** with avatar in topbar

---

## 🔧 Technology Stack

| Layer | Technology |
|-------|-----------|
| Frontend | HTML5, CSS3, Vanilla JS |
| Fonts | Playfair Display, DM Sans (Google Fonts) |
| Backend | Java 17, Spring Boot 3.2 |
| ORM | Spring Data JPA + Hibernate |
| DB (Dev) | H2 In-Memory |
| DB (Prod) | MySQL 8.0 |
| Auth | Session + JWT (configurable) |
| Build | Maven |

---

## 📝 Notes

- Frontend runs standalone using `localStorage` — perfect for demo/presentation
- Backend is production-ready with Spring Boot — connect MySQL for deployment
- All forms have client-side validation
- System auto-generates student IDs in format `KBH20240001`
- Admin count is hard-limited to 2 (as per hostel policy)

---

*Developed for Karmveer Boys Hostel — Smart Hostel Management System*
