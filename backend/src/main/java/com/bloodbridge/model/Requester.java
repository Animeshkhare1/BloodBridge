package com.bloodbridge.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Requester class — extends User.
 * Demonstrates: INHERITANCE (extends User), POLYMORPHISM (overrides getRole, displayProfile)
 */
@Entity
@Table(name = "requesters")
@PrimaryKeyJoinColumn(name = "user_id")
public class Requester extends User {

    @Column(name = "total_requests")
    private int totalRequests;

    // Constructors
    public Requester() {
        super();
        this.totalRequests = 0;
    }

    public Requester(String fullName, String email, String password, String phone,
                     String bloodGroup, String city) {
        super(fullName, email, password, phone, bloodGroup, Role.REQUESTER, city);
        this.totalRequests = 0;
    }

    // POLYMORPHISM — overrides abstract method from User
    @Override
    public String getRole() {
        return "REQUESTER";
    }

    // POLYMORPHISM — overrides abstract method from User
    @Override
    public String displayProfile() {
        return String.format("Requester: %s | City: %s | Total Requests: %d",
                getFullName(), getCity(), totalRequests);
    }

    public void incrementRequests() {
        this.totalRequests++;
    }

    // ── Getters & Setters ──
    public int getTotalRequests() { return totalRequests; }
    public void setTotalRequests(int totalRequests) { this.totalRequests = totalRequests; }
}
