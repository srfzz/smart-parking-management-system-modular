package com.smartparking.smart_parking_management_system.allocation.repository;

import java.util.Optional;

import com.smartparking.smart_parking_management_system.allocation.enity.SlotEntity;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.stereotype.Repository;

import jakarta.persistence.LockModeType;

@Repository
public interface SlotRepository extends JpaRepository<SlotEntity, Long> {
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<SlotEntity> findFirstByIsAvailableTrue();

    Optional<SlotEntity> findFirstByVehicleNumberAndIsAvailableFalse(String vehicleNumber);
}
