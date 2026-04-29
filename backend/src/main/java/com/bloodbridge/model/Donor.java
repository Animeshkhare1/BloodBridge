package com.bloodbridge.model;

import jakarta.persistence.*;
import java.time.LocalDate;

/**
 * Donor class — extends User.
 * Demonstrates: INHERITANCE (extends User), POLYMORPHISM (overrides getRole, displayProfile)
 */
@Entity
@Table(name = "donors")
@PrimaryKeyJoinColumn(name = "user_id")
public class Donor extends User implements Matchable {

    @Column(name = "is_available")
    private boolean isAvailable;

    @Column(name = "last_donated")
    private LocalDate lastDonated;

    @Column(name = "total_donations")
    private int totalDonations;

    // Constructors
    public Donor() {
        super();
        this.isAvailable = true;
        this.totalDonations = 0;
    }

    public Donor(String fullName, String email, String password, String phone,
                 String bloodGroup, String city) {
        super(fullName, email, password, phone, bloodGroup, Role.DONOR, city);
        this.isAvailable = true;
        this.totalDonations = 0;
    }

    // POLYMORPHISM — overrides abstract method from User
    @Override
    public String getRole() {
        return "DONOR";
    }

    // POLYMORPHISM — overrides abstract method from User
    @Override
    public String displayProfile() {
        return String.format("Donor: %s | Blood: %s | City: %s | Available: %s | Donations: %d",
                getFullName(), getBloodGroup(), getCity(), isAvailable ? "Yes" : "No", totalDonations);
    }

    // MATCHABLE interface implementation
    @Override
    public boolean isCompatibleWith(String requestedBloodGroup) {
        return BloodCompatibility.isCompatible(getBloodGroup(), requestedBloodGroup);
    }

    // Toggle availability
    public void toggleAvailability() {
        this.isAvailable = !this.isAvailable;
    }

    // Record a donation
    public void recordDonation() {
        this.totalDonations++;
        this.lastDonated = LocalDate.now();
        // Can't donate again within 90 days
        this.isAvailable = false;
    }

    // ── Getters & Setters ──
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }

    public LocalDate getLastDonated() { return lastDonated; }
    public void setLastDonated(LocalDate lastDonated) { this.lastDonated = lastDonated; }

    public int getTotalDonations() { return totalDonations; }
    public void setTotalDonations(int totalDonations) { this.totalDonations = totalDonations; }
}
