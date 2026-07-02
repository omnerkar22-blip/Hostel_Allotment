package com.hostel.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "events")
public class Event {

    @Id
    private String id;
    private String title;
    private String description;
    private LocalDate date;
    private String category; // e.g. Tournament, Cultural, Meeting
    private List<String> registeredStudentIds = new ArrayList<>();

    public Event() {
    }

    public Event(String title, String description, LocalDate date, String category) {
        this.title = title;
        this.description = description;
        this.date = date;
        this.category = category;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public List<String> getRegisteredStudentIds() { return registeredStudentIds; }
    public void setRegisteredStudentIds(List<String> registeredStudentIds) { this.registeredStudentIds = registeredStudentIds; }
}
