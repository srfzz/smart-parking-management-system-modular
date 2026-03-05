package com.smartparking.smart_parking_management_system.billing.service;

import com.smartparking.smart_parking_management_system.allocation.events.VehicleBillingEvent;
import com.smartparking.smart_parking_management_system.billing.event.BillingprocessedExitEvent;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class BillingService {
    private final ApplicationEventPublisher eventPublisher;

    public BillingService(ApplicationEventPublisher eventPublisher) {
        this.eventPublisher = eventPublisher;
    }

    @EventListener
    public void processBilling(VehicleBillingEvent event) {
        // Implement billing logic here (e.g., calculate parking fee based on duration)
        log.info("Processing billing for vehicle: {} at slot: {}", event.vehicleNumber(), event.slotNumber());
        eventPublisher.publishEvent(BillingprocessedExitEvent.builder()
                .vehicleNumber(event.vehicleNumber())
                .slotNumber(event.slotNumber())
                .build());
    }
}
