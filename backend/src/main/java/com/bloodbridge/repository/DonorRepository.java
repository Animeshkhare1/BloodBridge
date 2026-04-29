package com.bloodbridge.repository;

import com.bloodbridge.model.Donor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DonorRepository extends JpaRepository<Donor, Integer> {

    // Find available donors by blood group
    @Query("SELECT d FROM Donor d WHERE d.bloodGroup = :bloodGroup AND d.isAvailable = true")
    List<Donor> findAvailableByBloodGroup(@Param("bloodGroup") String bloodGroup);

    // Find available donors by city
    @Query("SELECT d FROM Donor d WHERE d.city = :city AND d.isAvailable = true")
    List<Donor> findAvailableByCity(@Param("city") String city);

    // Find available donors by blood group and city
    @Query("SELECT d FROM Donor d WHERE d.bloodGroup IN :bloodGroups AND d.isAvailable = true AND d.city = :city")
    List<Donor> findCompatibleDonors(@Param("bloodGroups") List<String> bloodGroups,
                                     @Param("city") String city);

    // Count available donors
    long countByIsAvailableTrue();
}
