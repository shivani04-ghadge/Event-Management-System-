package com.example.eventmanagement.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String location;

    // ✅ Change from String → LocalDate
    private LocalDate date;

    private double price;
    private int personCount;
    private String packageType;

    // ✅ Relationship with User (creator)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    // ✅ Constructors
    public Event() {}

    public Event(String title, String location, LocalDate date, double price, int personCount, String packageType) {
        this.title = title;
        this.location = location;
        this.date = date;
        this.price = price;
        this.personCount = personCount;
        this.packageType = packageType;
    }

    // ✅ Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getPersonCount() { return personCount; }
    public void setPersonCount(int personCount) { this.personCount = personCount; }

    public String getPackageType() { return packageType; }
    public void setPackageType(String packageType) { this.packageType = packageType; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}
