package com.bloodbridge;

import com.bloodbridge.model.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

/**
 * BloodBridgeTests — thorough test suite for all core functionality.
 * Covers: BloodCompatibility, Donor, Requester, BloodRequest logic.
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class BloodBridgeTests {

    // ── BLOOD COMPATIBILITY TESTS ──

    @Test
    @Order(1)
    @DisplayName("O- is universal donor — can donate to all blood groups")
    void testUniversalDonor() {
        List<String> all = BloodCompatibility.getAllBloodGroups();
        for (String group : all) {
            assertTrue(BloodCompatibility.isCompatible("O-", group),
                "O- should be compatible with " + group);
        }
    }

    @Test
    @Order(2)
    @DisplayName("AB+ can only donate to AB+")
    void testABPlusDonor() {
        assertTrue(BloodCompatibility.isCompatible("AB+", "AB+"));
        assertFalse(BloodCompatibility.isCompatible("AB+", "A+"));
        assertFalse(BloodCompatibility.isCompatible("AB+", "O+"));
    }

    @Test
    @Order(3)
    @DisplayName("A+ donor compatibility is correct")
    void testAPlusDonor() {
        assertTrue(BloodCompatibility.isCompatible("A+", "A+"));
        assertTrue(BloodCompatibility.isCompatible("A+", "AB+"));
        assertFalse(BloodCompatibility.isCompatible("A+", "B+"));
        assertFalse(BloodCompatibility.isCompatible("A+", "O+"));
    }

    @Test
    @Order(4)
    @DisplayName("Compatible donor groups list is not empty")
    void testGetCompatibleDonorGroups() {
        List<String> compatible = BloodCompatibility.getCompatibleDonorGroups("AB+");
        assertFalse(compatible.isEmpty());
        assertTrue(compatible.contains("O-")); // O- is universal
        assertTrue(compatible.contains("AB+"));
    }

    @Test
    @Order(5)
    @DisplayName("Invalid blood group returns false")
    void testInvalidBloodGroup() {
        assertFalse(BloodCompatibility.isCompatible("X+", "A+"));
    }

    // ── DONOR TESTS ──

    @Test
    @Order(6)
    @DisplayName("Donor is available by default after registration")
    void testDonorDefaultAvailability() {
        Donor donor = new Donor("Ravi Kumar", "ravi@test.com", "pass123",
                "9876543210", "O+", "Pune");
        assertTrue(donor.isAvailable());
    }

    @Test
    @Order(7)
    @DisplayName("Donor toggle availability works correctly")
    void testDonorToggleAvailability() {
        Donor donor = new Donor("Priya Shah", "priya@test.com", "pass123",
                "9876543211", "A+", "Mumbai");
        assertTrue(donor.isAvailable());
        donor.toggleAvailability();
        assertFalse(donor.isAvailable());
        donor.toggleAvailability();
        assertTrue(donor.isAvailable());
    }

    @Test
    @Order(8)
    @DisplayName("Recording donation increments count and marks unavailable")
    void testRecordDonation() {
        Donor donor = new Donor("Amit Joshi", "amit@test.com", "pass123",
                "9876543212", "B+", "Pune");
        assertEquals(0, donor.getTotalDonations());
        donor.recordDonation();
        assertEquals(1, donor.getTotalDonations());
        assertFalse(donor.isAvailable()); // can't donate again immediately
        assertNotNull(donor.getLastDonated());
    }

    @Test
    @Order(9)
    @DisplayName("Donor getRole returns DONOR")
    void testDonorGetRole() {
        Donor donor = new Donor();
        assertEquals("DONOR", donor.getRole());
    }

    @Test
    @Order(10)
    @DisplayName("Donor isCompatibleWith works via Matchable interface")
    void testDonorMatchable() {
        Donor donor = new Donor("Test", "t@t.com", "p", "123", "O-", "Pune");
        assertTrue(donor.isCompatibleWith("A+"));
        assertTrue(donor.isCompatibleWith("B+"));
        assertTrue(donor.isCompatibleWith("AB+"));
    }

    // ── REQUESTER TESTS ──

    @Test
    @Order(11)
    @DisplayName("Requester getRole returns REQUESTER")
    void testRequesterGetRole() {
        Requester req = new Requester();
        assertEquals("REQUESTER", req.getRole());
    }

    @Test
    @Order(12)
    @DisplayName("Requester total requests increments correctly")
    void testRequesterIncrementRequests() {
        Requester req = new Requester("Neha Patil", "neha@test.com", "pass",
                "9000000000", "A-", "Pune");
        assertEquals(0, req.getTotalRequests());
        req.incrementRequests();
        req.incrementRequests();
        assertEquals(2, req.getTotalRequests());
    }

    // ── BLOOD REQUEST TESTS ──

    @Test
    @Order(13)
    @DisplayName("Blood request default status is PENDING")
    void testBloodRequestDefaultStatus() {
        BloodRequest req = new BloodRequest(1, "Patient A", "O+", 2,
                "Pune Hospital", "Pune", BloodRequest.Urgency.CRITICAL,
                "9000000001", "Urgent need");
        assertEquals(BloodRequest.Status.PENDING, req.getStatus());
    }

    @Test
    @Order(14)
    @DisplayName("Blood request status update via Trackable interface works")
    void testBloodRequestStatusUpdate() {
        BloodRequest req = new BloodRequest();
        req.updateStatus("MATCHED");
        assertEquals("MATCHED", req.getCurrentStatus());
        req.updateStatus("FULFILLED");
        assertEquals("FULFILLED", req.getCurrentStatus());
    }

    @Test
    @Order(15)
    @DisplayName("CRITICAL urgency has highest priority")
    void testUrgencyPriority() {
        assertTrue(BloodRequest.Urgency.CRITICAL.getPriority() >
                   BloodRequest.Urgency.MODERATE.getPriority());
        assertTrue(BloodRequest.Urgency.MODERATE.getPriority() >
                   BloodRequest.Urgency.NORMAL.getPriority());
    }

    // ── POLYMORPHISM TEST ──

    @Test
    @Order(16)
    @DisplayName("Polymorphism — getRole behaves differently for Donor and Requester")
    void testPolymorphism() {
        Donor donor = new Donor();
        Requester requester = new Requester();
        assertNotEquals(donor.getRole(), requester.getRole());
        assertEquals("DONOR", donor.getRole());
        assertEquals("REQUESTER", requester.getRole());
    }
}
