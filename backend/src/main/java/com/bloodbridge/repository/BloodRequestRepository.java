package com.bloodbridge.repository;

import com.bloodbridge.model.BloodRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BloodRequestRepository extends JpaRepository<BloodRequest, Integer> {
    List<BloodRequest> findByStatus(BloodRequest.Status status);
    List<BloodRequest> findByRequesterId(int requesterId);
    List<BloodRequest> findByBloodGroupAndStatus(String bloodGroup, BloodRequest.Status status);
    List<BloodRequest> findByUrgencyOrderByCreatedAtDesc(BloodRequest.Urgency urgency);
    long countByStatus(BloodRequest.Status status);
}
