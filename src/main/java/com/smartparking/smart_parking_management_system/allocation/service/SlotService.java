package com.smartparking.smart_parking_management_system.allocation.service;

import com.smartparking.smart_parking_management_system.allocation.enity.SlotEntity;
import com.smartparking.smart_parking_management_system.allocation.events.VehicleBillingEvent;
import com.smartparking.smart_parking_management_system.allocation.events.VehicleSlotAllocatedEvent;
import com.smartparking.smart_parking_management_system.allocation.repository.SlotRepository;
import com.smartparking.smart_parking_management_system.entry.events.VehicleEnteredEvent;
import com.smartparking.smart_parking_management_system.entry.events.VehicleExitedEvent;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class SlotService {
    private final SlotRepository slotRepository;
    private final ApplicationEventPublisher eventPublisher;

    public SlotService(SlotRepository slotRepository, ApplicationEventPublisher eventPublisher) {
        this.slotRepository = slotRepository;
        this.eventPublisher = eventPublisher;
    }

    @EventListener
    @Transactional
    public void handleVehicleEntryEvent(VehicleEnteredEvent event) {

        SlotEntity slotEntity = slotRepository.findFirstByIsAvailableTrue()
                .orElseThrow(() -> new RuntimeException("No slots available"));

        slotEntity.setAvailable(false);
        slotEntity.setVehicleNumber(event.vehicleNumber());
        slotRepository.save(slotEntity);
        eventPublisher.publishEvent(VehicleSlotAllocatedEvent.builder()
                .vehicleNumber(event.vehicleNumber())
                .slotNumber(slotEntity.getSlotNumber())
                .build());
        log.info("Allocated slot {} for vehicle {}", slotEntity.getSlotNumber(), event.vehicleNumber());
    }

    @EventListener
    @Transactional
    public void handleVehicleExitEvent(VehicleExitedEvent event) {
        SlotEntity slotEntity = slotRepository.findFirstByVehicleNumberAndIsAvailableFalse(event.vehicleNumber())
                .orElseThrow(() -> new RuntimeException("Slot not found for vehicle: " + event.vehicleNumber()));
        slotEntity.setAvailable(true);
        slotEntity.setVehicleNumber(null);
        slotRepository.save(slotEntity);
        eventPublisher.publishEvent(VehicleBillingEvent.builder()
                .vehicleNumber(event.vehicleNumber())
                .slotNumber(slotEntity.getSlotNumber())
                .build());
        log.info("Freed slot {} from vehicle {}", slotEntity.getSlotNumber(), event.vehicleNumber());
    }

}
