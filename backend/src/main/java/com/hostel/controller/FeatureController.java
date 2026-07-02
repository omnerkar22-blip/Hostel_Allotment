package com.hostel.controller;

import com.hostel.model.*;
import com.hostel.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class FeatureController {

    @Autowired
    private GatePassRepository gatePassRepository;

    @Autowired
    private VisitorRepository visitorRepository;

    @Autowired
    private MessMenuRepository messMenuRepository;

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private StudentRepository studentRepository;

    // --- GATE PASS ENDPOINTS ---

    @PostMapping("/student/{studentId}/gatepass")
    public ResponseEntity<?> applyGatePass(@PathVariable("studentId") String studentId, @RequestBody GatePass gatePass) {
        Optional<Student> studentOpt = studentRepository.findById(studentId);
        if (studentOpt.isEmpty()) return ResponseEntity.badRequest().body("Student not found");
        
        gatePass.setStudentId(studentId);
        gatePass.setStudentName(studentOpt.get().getName());
        gatePass.setStatus("pending");
        gatePass.setAppliedAt(LocalDateTime.now());
        gatePassRepository.save(gatePass);
        return ResponseEntity.ok(gatePass);
    }

    @GetMapping("/student/{studentId}/gatepass")
    public ResponseEntity<List<GatePass>> getStudentGatePasses(@PathVariable("studentId") String studentId) {
        return ResponseEntity.ok(gatePassRepository.findByStudentId(studentId));
    }

    @GetMapping("/admin/gatepass")
    public ResponseEntity<List<GatePass>> getAllGatePasses() {
        return ResponseEntity.ok(gatePassRepository.findAll());
    }

    @PutMapping("/admin/gatepass/{id}/status")
    public ResponseEntity<?> updateGatePassStatus(@PathVariable("id") String id, @RequestBody java.util.Map<String, String> body) {
        Optional<GatePass> gpOpt = gatePassRepository.findById(id);
        if (gpOpt.isEmpty()) return ResponseEntity.badRequest().body("Gate Pass not found");

        GatePass gp = gpOpt.get();
        gp.setStatus(body.get("status"));
        gatePassRepository.save(gp);
        
        // Notify student
        Optional<Student> studentOpt = studentRepository.findById(gp.getStudentId());
        if (studentOpt.isPresent()) {
            Student student = studentOpt.get();
            Notification notif = new Notification();
            notif.setId(java.util.UUID.randomUUID().toString());
            notif.setTitle("Gate Pass " + gp.getStatus());
            notif.setMessage("Your gate pass to " + gp.getDestination() + " has been " + gp.getStatus());
            notif.setType("general");
            notif.setDate(LocalDate.now());
            notif.setRead(false);
            student.getNotifications().add(notif);
            studentRepository.save(student);
        }
        
        return ResponseEntity.ok(gp);
    }

    // --- VISITOR ENDPOINTS ---

    @PostMapping("/student/{studentId}/visitors")
    public ResponseEntity<?> applyVisitor(@PathVariable("studentId") String studentId, @RequestBody Visitor visitor) {
        Optional<Student> studentOpt = studentRepository.findById(studentId);
        if (studentOpt.isEmpty()) return ResponseEntity.badRequest().body("Student not found");

        visitor.setStudentId(studentId);
        visitor.setStudentName(studentOpt.get().getName());
        visitor.setStatus("pending");
        visitorRepository.save(visitor);
        return ResponseEntity.ok(visitor);
    }

    @PutMapping("/admin/visitors/{id}/status")
    public ResponseEntity<?> updateVisitorStatus(@PathVariable("id") String id, @RequestBody java.util.Map<String, String> body) {
        Optional<Visitor> vOpt = visitorRepository.findById(id);
        if (vOpt.isEmpty()) return ResponseEntity.badRequest().body("Visitor not found");

        Visitor v = vOpt.get();
        String newStatus = body.get("status");
        v.setStatus(newStatus);
        if ("approved".equals(newStatus)) {
            v.setCheckInTime(LocalDateTime.now());
        }
        visitorRepository.save(v);

        // Notify student
        Optional<Student> studentOpt = studentRepository.findById(v.getStudentId());
        if (studentOpt.isPresent()) {
            Student student = studentOpt.get();
            Notification notif = new Notification();
            notif.setId(java.util.UUID.randomUUID().toString());
            notif.setTitle("Visitor Request " + newStatus);
            notif.setMessage("Your visitor request for " + v.getVisitorName() + " has been " + newStatus);
            notif.setType("general");
            notif.setDate(java.time.LocalDate.now());
            notif.setRead(false);
            student.getNotifications().add(notif);
            studentRepository.save(student);
        }

        return ResponseEntity.ok(v);
    }

    @GetMapping("/admin/visitors")
    public ResponseEntity<List<Visitor>> getAllVisitors() {
        return ResponseEntity.ok(visitorRepository.findAll());
    }

    @GetMapping("/student/{studentId}/visitors")
    public ResponseEntity<List<Visitor>> getStudentVisitors(@PathVariable("studentId") String studentId) {
        return ResponseEntity.ok(visitorRepository.findByStudentId(studentId));
    }

    @PutMapping("/admin/visitors/{id}/checkout")
    public ResponseEntity<?> checkoutVisitor(@PathVariable("id") String id) {
        Optional<Visitor> vOpt = visitorRepository.findById(id);
        if (vOpt.isEmpty()) return ResponseEntity.badRequest().body("Visitor not found");

        Visitor v = vOpt.get();
        v.setCheckOutTime(LocalDateTime.now());
        visitorRepository.save(v);
        return ResponseEntity.ok(v);
    }

    // --- MESS MENU ENDPOINTS ---

    @GetMapping("/mess-menu")
    public ResponseEntity<List<MessMenu>> getMessMenu() {
        return ResponseEntity.ok(messMenuRepository.findAll());
    }

    @PutMapping("/admin/mess-menu/{day}")
    public ResponseEntity<?> updateMessMenu(@PathVariable("day") String day, @RequestBody MessMenu menu) {
        menu.setId(day);
        menu.setDayOfWeek(day);
        messMenuRepository.save(menu);
        return ResponseEntity.ok(menu);
    }

    // --- EVENT ENDPOINTS ---

    @GetMapping("/events")
    public ResponseEntity<List<Event>> getAllEvents() {
        return ResponseEntity.ok(eventRepository.findAll());
    }

    @PostMapping("/admin/events")
    public ResponseEntity<?> createEvent(@RequestBody Event event) {
        eventRepository.save(event);
        return ResponseEntity.ok(event);
    }

    @PostMapping("/student/{studentId}/events/{eventId}/register")
    public ResponseEntity<?> registerForEvent(@PathVariable("studentId") String studentId, @PathVariable("eventId") String eventId) {
        Optional<Event> eventOpt = eventRepository.findById(eventId);
        if (eventOpt.isEmpty()) return ResponseEntity.badRequest().body("Event not found");

        Event event = eventOpt.get();
        if (!event.getRegisteredStudentIds().contains(studentId)) {
            event.getRegisteredStudentIds().add(studentId);
            eventRepository.save(event);
        }
        return ResponseEntity.ok(event);
    }

    // --- FEE REMINDER ENDPOINT ---

    @PostMapping("/admin/fee-reminders")
    public ResponseEntity<?> sendFeeReminders() {
        List<Student> students = studentRepository.findAll();
        int count = 0;
        for (Student s : students) {
            if ("active".equals(s.getStatus()) && s.getDeposit() != null && s.getDeposit().getPending() > 0) {
                Notification notif = new Notification();
                notif.setId(java.util.UUID.randomUUID().toString());
                notif.setTitle("Pending Fee Reminder");
                notif.setMessage("You have a pending amount of ₹" + s.getDeposit().getPending() + ". Please clear your dues.");
                notif.setType("fee");
                notif.setDate(LocalDate.now());
                notif.setRead(false);
                
                s.getNotifications().add(notif);
                studentRepository.save(s);
                count++;
            }
        }
        return ResponseEntity.ok("{\"message\": \"Sent reminders to " + count + " students\"}");
    }
}
