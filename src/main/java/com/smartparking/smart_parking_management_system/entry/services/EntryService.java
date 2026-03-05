package com.smartparking.smart_parking_management_system.entry.services;

import java.time.LocalDateTime;

import com.smartparking.smart_parking_management_system.entry.enity.EntryEnity;
import com.smartparking.smart_parking_management_system.entry.events.VehicleEnteredEvent;
import com.smartparking.smart_parking_management_system.entry.repository.EntryRepository;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;

@Service
public class EntryService {

    private final EntryRepository entryRepository;
    private final ApplicationEventPublisher eventPublisher;

    public EntryService(EntryRepository entryRepository, ApplicationEventPublisher eventPublisher) {
        this.entryRepository = entryRepository;
        this.eventPublisher = eventPublisher;
    }

    @Transactional
    public void vehicleEntry(String vehicleNumber) {
        // Create a new entry record
        EntryEnity entry = EntryEnity.builder()
                .vehiclenumber(vehicleNumber)
                .entryTime(LocalDateTime.now())
                .active(true)
                .build();
        entryRepository.save(entry);
        eventPublisher.publishEvent(
                VehicleEnteredEvent.builder().vehicleNumber(vehicleNumber).entryTime(LocalDateTime.now()).build());
    }

}
