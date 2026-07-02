# Testing Guide - Karmveer Hostel Management System

## Prerequisites
- MongoDB Atlas cluster running and accessible
- Spring Boot backend running on `http://localhost:8080`
- Frontend server running (or open HTML files directly)

## Testing Instructions

### 1. **Dashboard - Dynamic Room Occupancy Display** ✅
Test that rooms show as occupied only when a student is present.

**Steps:**
1. Login to admin dashboard
2. Go to **Dashboard** section
3. Verify stats show: Total Rooms, Occupied, Vacant
4. Go to **Room Map** section
5. Check rooms are color-coded:
   - 🔴 **Red/Occupied**: Shows room ID + student present
   - 🟢 **Green/Vacant**: Empty rooms
6. Click on any room to see student details

**Expected:** Room occupancy updates dynamically based on room allocation/checkin

---

### 2. **Checkout with Fine Validation** ✅
Test that checkout is blocked if student has pending fines.

**Steps:**
1. Go to **All Students** section
2. Find a student with pending fines (marked with ⚠️ in fines list)
3. Click **🚪 Checkout** button
4. **Expected Result 1 (With Pending Fines):**
   - Error message: "Cannot checkout: Student has pending fines"
   - Shows pending fine amount
5. Go to **Fines** section
6. Click **Mark Paid** for all student's fines
7. Return to **All Students** and click **🚪 Checkout** again
8. **Expected Result 2 (After Clearing Fines):**
   - Success message shown
   - Refund amount calculated and displayed
   - Room status changes to **Vacant**
   - Student status changes to **left**

**Expected endpoints called:**
- `POST /api/admin/students/{id}/checkout`
- Response includes `allFinesPaid: true/false`

---

### 3. **Room Allocation & Shifting** ✅
Test smart room allocation and room shifting functionality.

**Part A: Room Allocation**
1. Go to **Register Student** section
2. Fill student details
3. Choose **Wing Preference** and **Floor Preference**
   - Select Wing: A, B, C, or D
   - Select Floor: Ground Floor, 1st Floor, etc.
4. OR manually specify a room (e.g., A-101)
5. Click **Register** button
6. **Expected:** Message shows "Room A-101 allocated" with room ID
7. Go to **Room Allocation** section
8. Verify the new student appears in allocation list
9. Verify room is marked as **Occupied**

**Part B: Room Shifting**
1. In **Room Allocation** section, find the "Shift Room" tab
2. Select a student who has a room
3. Select a **New Room** (must be vacant)
4. Add a **Reason** (e.g., "Better floor location")
5. Click **Shift** button
6. **Expected:** 
   - Old room becomes vacant
   - New room becomes occupied with student
   - Success message shows: "Shifted to room X-XXX!"

**Expected endpoints:**
- `POST /api/admin/rooms/allocate`
- `POST /api/admin/rooms/shift`
- `GET /api/admin/rooms/allocation-list`

---

### 4. **Deposit & Fees Modules** ✅
Test deposit tracking and payment processing.

**Steps:**
1. Go to **Deposits & Payments** section
2. Verify all students are listed with:
   - Total deposit amount (₹15,000)
   - Amount paid so far
   - Pending amount
   - Payment status (Paid/Partial/Pending)
3. Click **+ Pay** button for any student
4. Enter an amount (e.g., ₹5,000)
5. Click **Submit Payment**
6. **Expected:**
   - Success message: "₹5,000 payment recorded"
   - Pending amount decreases
   - Payment status updates to "Partial" or "Paid"
7. Verify deposit appears in database

**Expected endpoints:**
- `GET /api/admin/deposits`
- `GET /api/admin/students/{id}/deposit`
- `POST /api/admin/students/{id}/payment`

---

### 5. **Fines Management** ✅
Test fine creation, viewing, and payment.

**Steps:**
1. Go to **Fines** section
2. View all fines:
   - Student name and room
   - Fine reason
   - Fine amount
   - Status (Pending/Paid)
   - Date added
3. Click **Mark Paid** button for any pending fine
4. **Expected:** Fine status changes from "Pending" to "Paid" (green badge)
5. Scroll down to "Add Fine" section
6. Select a student
7. Enter reason (e.g., "Damaged furniture")
8. Enter amount (e.g., ₹500)
9. Click **Submit Fine**
10. **Expected:**
    - Success message: "Fine added"
    - Fine appears in the fines list
    - Shows as "Pending" status

**Expected endpoints:**
- `GET /api/admin/fines`
- `GET /api/admin/students/{id}/fines`
- `POST /api/admin/students/{id}/fine`
- `PUT /api/admin/students/{sid}/fine/{fid}/paid`

---

### 6. **Accessories Module** ✅
Test accessory issue and return functionality.

**Steps:**
1. Go to **Accessories/Inventory** section
2. View all students with their issued items:
   - Student name and room
   - List of accessories (Bedsheet, Pillow, Mattress, etc.)
   - Check-in date
3. Click **+ Issue** button for any student
4. **In modal:**
   - Select accessory items (checkboxes)
   - Multiple items can be selected
5. Click **Submit**
6. **Expected:**
   - Success message: "X item(s) issued"
   - Accessories list updates for student
7. (Future) Click **X** on any accessory to return it
8. **Expected:** Accessory removed from student's list

**Expected endpoints:**
- `POST /api/admin/students/{id}/accessories`
- `DELETE /api/admin/students/{sid}/accessories/{item}`

---

### 7. **Complaints, Notice Board & Notifications** ✅
Test all communication modules.

**Part A: Complaints**
1. Go to **Complaints** section
2. View all complaints:
   - Student name and room
   - Complaint title
   - Description
   - Date filed
   - Status (Open/In-Progress/Resolved)
3. Click **✅ Resolve** button for any open complaint
4. **Expected:** Status changes to "Resolved" (green badge)

**Part B: Notice Board**
1. Go to **Notice Board** section
2. View all notices:
   - Title, content, priority level, date, author
   - Color-coded by priority (High=Red, Medium=Yellow, Low=Blue)
3. Click **🗑** to delete any notice
4. Scroll down to "Post New Notice"
5. Fill:
   - Title (e.g., "Water Supply Notice")
   - Content (description)
   - Priority (High/Medium/Low)
6. Click **Post Notice**
7. **Expected:**
   - Success message: "Notice posted to all students!"
   - Notice appears at top of list (newest first)
   - Auto-notification sent to all active students

**Part C: Notifications**
1. Go to **Send Notifications** section
2. Select target:
   - **All Students**: Send to all active students
   - **Wing**: Select specific wing (A/B/C/D)
   - **Individual**: Select specific student
3. Enter notification:
   - Title (e.g., "Maintenance Scheduled")
   - Message (e.g., "Water supply will be interrupted tomorrow 6-8 AM")
   - Type (General/Fee/Fine/Maintenance/Announcement)
4. Click **Send**
5. **Expected:**
   - Success message: "Notification sent"
   - Student receives notification in their notifications panel

**Expected endpoints:**
- Complaints: `GET /api/admin/complaints`, `PUT /api/admin/students/{sid}/complaints/{cid}/resolve`
- Notices: `GET /api/notices`, `POST /api/notices`, `PUT /api/notices/{id}`, `DELETE /api/notices/{id}`
- Notifications: `POST /api/admin/notifications/all`, `POST /api/admin/notifications/wing/{wing}`, `POST /api/admin/notifications/student/{id}`

---

## Database Schema Verification

To verify all data is persisting correctly in MongoDB:

```javascript
// In MongoDB Compass or MongoDB Shell:
use karmveer_hostel;

// 1. Check Admins collection
db.admins.find().pretty();

// 2. Check Students with embedded data
db.students.find({roomNo: {$ne: null}}).pretty();

// 3. Check Rooms
db.rooms.find({status: "occupied"}).pretty();

// 4. Check Notices
db.notices.find().sort({date: -1}).pretty();
```

---

## Common Issues & Troubleshooting

| Issue | Solution |
|-------|----------|
| Rooms not showing as occupied | Verify `room.studentId` is set in database |
| Checkout fails with error | Check all student fines are marked as "paid" |
| Allocation fails | Ensure vacant rooms exist and have status: "vacant" |
| Fines not visible | Check `studentId` matches between student and fines |
| Notifications not received | Verify student status is "active" |
| MongoDB connection error | Check MongoDB URI in `application.properties` |

---

## Admin Credentials

```
Admin 1:
  Username: admin1
  Password: admin@123
  Role: Warden

Admin 2:
  Username: admin2
  Password: hostel@456
  Role: Assistant Warden
```

---

## Features Checklist

- ✅ Dashboard shows dynamic room occupancy
- ✅ Checkout validates all fines are cleared
- ✅ Room allocation with smart matching
- ✅ Room shifting functionality
- ✅ Deposit & payment tracking
- ✅ Fines management (add/mark paid)
- ✅ Accessories issue and tracking
- ✅ Complaints filing and resolution
- ✅ Notice board with priority levels
- ✅ Notification system (all/wing/individual)
- ✅ Admin persistence in MongoDB
- ✅ All data fully connected to database

---

## Next Steps (Optional Enhancements)

1. Add accessory return confirmation workflow
2. Implement admin audit logging
3. Add SMS/Email notifications
4. Create student dashboard for viewing their details
5. Add report generation (PDF exports)
6. Implement role-based access control for different admin roles
