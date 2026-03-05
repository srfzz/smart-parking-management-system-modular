package com.smartparking.smart_parking_management_system.entry.repository;

import java.util.Optional;

import com.smartparking.smart_parking_management_system.entry.enity.EntryEnity;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EntryRepository extends JpaRepository<EntryEnity, Long> {

    Optional<EntryEnity> findByVehiclenumber(String vehicleNumber);

}
