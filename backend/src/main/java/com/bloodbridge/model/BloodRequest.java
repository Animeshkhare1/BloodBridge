package com.bloodbridge.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * BloodRequest — represents an emergency blood request.
 * Demonstrates: ENCAPSULATION, Trackable interface (ABSTRACTION)
 */
@Entity
@Table(name = "blood_requests")
public class BloodRequest implements Trackable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "requester_id", nullable = false)
    private int requesterId;

    @Column(name = "patient_name", nullable = false)
    private String patientName;

    @Column(name = "blood_group", nullable = false)
    private String bloodGroup;

    @Column(name = "units_needed", nullable = false)
    private int unitsNeeded;

    @Column(name = "hospital_name", nullable = false)
    private String hospitalName;

    @Column(nullable = false)
    private String city;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Urgency urgency;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status;

    @Column(name = "contact_number", nullable = false)
    private String contactNumber;

    private String description;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    public enum Urgency {
        CRITICAL, MODERATE, NORMAL;

        public int getPriority() {
            switch (this) {
                case CRITICAL: return 3;
                case MODERATE: return 2;
                case NORMAL:   return 1;
                default:       return 0;
            }
        }
    }

    public enum Status {
        PENDING, MATCHED, FULFILLED, CANCELLED
    }

    // Constructors
    public BloodRequest() {
        this.status = Status.PENDING;
        this.createdAt = LocalDateTime.now();
    }

    public BloodRequest(int requesterId, String patientName, String bloodGroup,
                        int unitsNeeded, String hospitalName, String city,
                        Urgency urgency, String contactNumber, String description) {
        this.requesterId = requesterId;
        this.patientName = patientName;
        this.bloodGroup = bloodGroup;
        this.unitsNeeded = unitsNeeded;
        this.hospitalName = hospitalName;
        this.city = city;
        this.urgency = urgency;
        this.contactNumber = contactNumber;
        this.description = description;
        this.status = Status.PENDING;
        this.createdAt = LocalDateTime.now();
    }

    // TRACKABLE interface implementation — ABSTRACTION
    @Override
    public void updateStatus(String newStatus) {
        this.status = Status.valueOf(newStatus.toUpperCase());
    }

    @Override
    public String getCurrentStatus() {
        return this.status.name();
    }

    // ── Getters & Setters ──
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getRequesterId() { return requesterId; }
    public void setRequesterId(int requesterId) { this.requesterId = requesterId; }

    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }

    public String getBloodGroup() { return bloodGroup; }
    public void setBloodGroup(String bloodGroup) { this.bloodGroup = bloodGroup; }

    public int getUnitsNeeded() { return unitsNeeded; }
    public void setUnitsNeeded(int unitsNeeded) { this.unitsNeeded = unitsNeeded; }

    public String getHospitalName() { return hospitalName; }
    public void setHospitalName(String hospitalName) { this.hospitalName = hospitalName; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public Urgency getUrgency() { return urgency; }
    public void setUrgency(Urgency urgency) { this.urgency = urgency; }

    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    public String getContactNumber() { return contactNumber; }
    public void setContactNumber(String contactNumber) { this.contactNumber = contactNumber; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
