package com.bloodbridge.controller;

import com.bloodbridge.model.*;
import com.bloodbridge.repository.*;
import com.bloodbridge.service.MatchingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

/**
 * BloodBridgeController — main REST API controller.
 * Handles all frontend requests.
 */
@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class BloodBridgeController {

    @Autowired private UserRepository userRepository;
    @Autowired private DonorRepository donorRepository;
    @Autowired private BloodRequestRepository requestRepository;
    @Autowired private MatchingService matchingService;

    // ── AUTH ──

    @PostMapping("/register/donor")
    public ResponseEntity<?> registerDonor(@RequestBody Map<String, String> body) {
        if (userRepository.existsByEmail(body.get("email"))) {
            return ResponseEntity.badRequest().body(Map.of("error", "Email already registered"));
        }
        Donor donor = new Donor(
            body.get("fullName"), body.get("email"), body.get("password"),
            body.get("phone"), body.get("bloodGroup"), body.get("city")
        );
        donor.setRoleEnum(User.Role.DONOR);
        donorRepository.save(donor);
        return ResponseEntity.ok(Map.of("message", "Donor registered successfully!", "id", donor.getId()));
    }

    @PostMapping("/register/requester")
    public ResponseEntity<?> registerRequester(@RequestBody Map<String, String> body) {
        if (userRepository.existsByEmail(body.get("email"))) {
            return ResponseEntity.badRequest().body(Map.of("error", "Email already registered"));
        }
        Requester requester = new Requester(
            body.get("fullName"), body.get("email"), body.get("password"),
            body.get("phone"), body.get("bloodGroup"), body.get("city")
        );
        requester.setRoleEnum(User.Role.REQUESTER);
        userRepository.save(requester);
        return ResponseEntity.ok(Map.of("message", "Account created successfully!", "id", requester.getId()));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        Optional<User> user = userRepository.findByEmail(body.get("email"));
        if (user.isEmpty() || !user.get().getPassword().equals(body.get("password"))) {
            return ResponseEntity.badRequest().body(Map.of("error", "Invalid email or password"));
        }
        User u = user.get();
        return ResponseEntity.ok(Map.of(
            "id", u.getId(),
            "name", u.getFullName(),
            "email", u.getEmail(),
            "role", u.getRole(),
            "bloodGroup", u.getBloodGroup(),
            "city", u.getCity()
        ));
    }

    // ── BLOOD REQUESTS ──

    @PostMapping("/requests")
    public ResponseEntity<?> createRequest(@RequestBody Map<String, String> body) {
        BloodRequest req = new BloodRequest(
            Integer.parseInt(body.get("requesterId")),
            body.get("patientName"),
            body.get("bloodGroup"),
            Integer.parseInt(body.get("unitsNeeded")),
            body.get("hospitalName"),
            body.get("city"),
            BloodRequest.Urgency.valueOf(body.get("urgency").toUpperCase()),
            body.get("contactNumber"),
            body.get("description")
        );
        requestRepository.save(req);
        return ResponseEntity.ok(Map.of("message", "Request posted successfully!", "id", req.getId()));
    }

    @GetMapping("/requests")
    public ResponseEntity<?> getAllRequests() {
        return ResponseEntity.ok(matchingService.getPrioritizedRequests());
    }

    @GetMapping("/requests/pending")
    public ResponseEntity<?> getPendingRequests() {
        return ResponseEntity.ok(requestRepository.findByStatus(BloodRequest.Status.PENDING));
    }

    @PutMapping("/requests/{id}/status")
    public ResponseEntity<?> updateRequestStatus(@PathVariable int id, @RequestBody Map<String, String> body) {
        Optional<BloodRequest> req = requestRepository.findById(id);
        if (req.isEmpty()) return ResponseEntity.notFound().build();
        req.get().updateStatus(body.get("status"));
        requestRepository.save(req.get());
        return ResponseEntity.ok(Map.of("message", "Status updated"));
    }

    // ── DONORS ──

    @GetMapping("/donors")
    public ResponseEntity<?> getAllDonors() {
        return ResponseEntity.ok(donorRepository.findAll());
    }

    @GetMapping("/donors/available")
    public ResponseEntity<?> getAvailableDonors() {
        return ResponseEntity.ok(donorRepository.findAll().stream()
                .filter(Donor::isAvailable).toList());
    }

    @GetMapping("/donors/match/{requestId}")
    public ResponseEntity<?> getMatchingDonors(@PathVariable int requestId) {
        Optional<BloodRequest> req = requestRepository.findById(requestId);
        if (req.isEmpty()) return ResponseEntity.notFound().build();
        List<Donor> matched = matchingService.findCompatibleDonors(req.get());
        return ResponseEntity.ok(matched);
    }

    @PutMapping("/donors/{id}/toggle")
    public ResponseEntity<?> toggleAvailability(@PathVariable int id) {
        Optional<Donor> donor = donorRepository.findById(id);
        if (donor.isEmpty()) return ResponseEntity.notFound().build();
        donor.get().toggleAvailability();
        donorRepository.save(donor.get());
        return ResponseEntity.ok(Map.of("available", donor.get().isAvailable()));
    }

    // ── DASHBOARD STATS ──

    @GetMapping("/stats")
    public ResponseEntity<?> getStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalDonors", donorRepository.count());
        stats.put("availableDonors", donorRepository.countByIsAvailableTrue());
        stats.put("totalRequests", requestRepository.count());
        stats.put("pendingRequests", requestRepository.countByStatus(BloodRequest.Status.PENDING));
        stats.put("fulfilledRequests", requestRepository.countByStatus(BloodRequest.Status.FULFILLED));
        stats.put("criticalRequests", requestRepository.findByUrgencyOrderByCreatedAtDesc(BloodRequest.Urgency.CRITICAL).size());
        return ResponseEntity.ok(stats);
    }
}
