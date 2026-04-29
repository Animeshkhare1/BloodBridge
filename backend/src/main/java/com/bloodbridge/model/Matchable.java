package com.bloodbridge.model;

/**
 * Matchable Interface — defines contract for blood compatibility checking.
 * Demonstrates: ABSTRACTION (interface)
 */
public interface Matchable {
    boolean isCompatibleWith(String requestedBloodGroup);
}
