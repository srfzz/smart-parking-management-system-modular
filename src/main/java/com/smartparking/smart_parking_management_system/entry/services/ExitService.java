package com.smartparking.smart_parking_management_system.entry.services;

import com.smartparking.smart_parking_management_system.entry.enity.EntryEnity;
import com.smartparking.smart_parking_management_system.entry.events.VehicleExitedEvent;
import com.smartparking.smart_parking_management_system.entry.repository.EntryRepository;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;

@Service
public class ExitService {

    private final EntryRepository entryRepository;
    private final ApplicationEventPublisher eventPublisher;

    public ExitService(EntryRepository entryRepository, ApplicationEventPublisher eventPublisher) {
        this.entryRepository = entryRepository;
        this.eventPublisher = eventPublisher;
    }

    @Transactional
    public void vehicleExit(String vehicleNumber) {
        EntryEnity vehicleEntry = entryRepository.findByVehiclenumber(vehicleNumber)
                .orElseThrow(() -> new RuntimeException("Vehicle not found: " + vehicleNumber));
        vehicleEntry.setExitTime(java.time.LocalDateTime.now());
        entryRepository.save(vehicleEntry);
        // Publish an event to notify other components (e.g., allocation service)
        eventPublisher.publishEvent(VehicleExitedEvent.builder()
                .vehicleNumber(vehicleNumber)
                .build());

    }

}
