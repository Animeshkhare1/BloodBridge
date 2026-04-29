package com.bloodbridge.service;

import com.bloodbridge.model.*;
import com.bloodbridge.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;

/**
 * MatchingService — core blood donor-request matching engine.
 * Prioritizes CRITICAL requests first, then finds compatible donors.
 */
@Service
public class MatchingService {

    @Autowired
    private DonorRepository donorRepository;

    @Autowired
    private BloodRequestRepository requestRepository;

    /**
     * Find compatible donors for a blood request.
     * Uses BloodCompatibility to find all compatible blood groups,
     * then filters available donors.
     */
    public List<Donor> findCompatibleDonors(BloodRequest request) {
        // Get all compatible donor blood groups
        List<String> compatibleGroups = BloodCompatibility.getCompatibleDonorGroups(request.getBloodGroup());

        // Find donors in same city first (priority), then all cities
        List<Donor> sameCityDonors = donorRepository.findCompatibleDonors(compatibleGroups, request.getCity());

        if (!sameCityDonors.isEmpty()) {
            return sameCityDonors;
        }

        // Fallback — find from any city
        List<Donor> allDonors = new ArrayList<>();
        for (String group : compatibleGroups) {
            allDonors.addAll(donorRepository.findAvailableByBloodGroup(group));
        }
        return allDonors;
    }

    /**
     * Get all pending requests sorted by urgency (CRITICAL first).
     */
    public List<BloodRequest> getPrioritizedRequests() {
        List<BloodRequest> pending = requestRepository.findByStatus(BloodRequest.Status.PENDING);
        pending.sort((a, b) -> b.getUrgency().getPriority() - a.getUrgency().getPriority());
        return pending;
    }

    /**
     * Auto-match a request with the best available donor.
     */
    public Optional<Donor> autoMatch(BloodRequest request) {
        List<Donor> compatible = findCompatibleDonors(request);
        if (compatible.isEmpty()) return Optional.empty();

        // Prefer donor with most donations (experienced donor)
        return compatible.stream()
                .max(Comparator.comparingInt(Donor::getTotalDonations));
    }
}
