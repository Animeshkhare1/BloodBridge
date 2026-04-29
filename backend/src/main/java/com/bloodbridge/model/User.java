package com.bloodbridge.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Abstract base class for all users in BloodBridge.
 * Demonstrates: ABSTRACTION (abstract class), ENCAPSULATION (private fields)
 */
@Entity
@Table(name = "users")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "full_name", nullable = false)
    private String fullName;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String phone;

    @Column(name = "blood_group", nullable = false)
    private String bloodGroup;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    private String city;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    public enum Role {
        DONOR, REQUESTER, ADMIN
    }

    // Constructor
    public User() {
        this.createdAt = LocalDateTime.now();
    }

    public User(String fullName, String email, String password, String phone,
                String bloodGroup, Role role, String city) {
        this.fullName = fullName;
        this.email = email;
        this.password = password;
        this.phone = phone;
        this.bloodGroup = bloodGroup;
        this.role = role;
        this.city = city;
        this.createdAt = LocalDateTime.now();
    }

    // Abstract method — POLYMORPHISM: each subclass implements differently
    public abstract String getRole();

    // Abstract method — each user type displays profile differently
    public abstract String displayProfile();

    // ── Getters & Setters (ENCAPSULATION) ──
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getBloodGroup() { return bloodGroup; }
    public void setBloodGroup(String bloodGroup) { this.bloodGroup = bloodGroup; }

    public Role getRoleEnum() { return role; }
    public void setRoleEnum(Role role) { this.role = role; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
