package com.bloodbridge.model;

/**
 * Trackable Interface — defines contract for status tracking.
 * Demonstrates: ABSTRACTION (interface)
 */
public interface Trackable {
    void updateStatus(String newStatus);
    String getCurrentStatus();
}
