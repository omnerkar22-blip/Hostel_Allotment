package com.hostel.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Document(collection = "gate_passes")
public class GatePass {

    @Id
    private String id;
    private String studentId;
    private String studentName;
    private String destination;
    private String reason;
    private LocalDate departureDate;
    private LocalDate returnDate;
    private String status = "pending"; // pending, approved, rejected
    private LocalDateTime appliedAt;

    public GatePass() {
        this.appliedAt = LocalDateTime.now();
    }

    public GatePass(String studentId, String studentName, String destination, String reason, LocalDate departureDate, LocalDate returnDate) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.destination = destination;
        this.reason = reason;
        this.departureDate = departureDate;
        this.returnDate = returnDate;
        this.status = "pending";
        this.appliedAt = LocalDateTime.now();
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }

    public LocalDate getDepartureDate() { return departureDate; }
    public void setDepartureDate(LocalDate departureDate) { this.departureDate = departureDate; }

    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getAppliedAt() { return appliedAt; }
    public void setAppliedAt(LocalDateTime appliedAt) { this.appliedAt = appliedAt; }
}
