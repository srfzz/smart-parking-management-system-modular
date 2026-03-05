package com.smartparking.smart_parking_management_system.notification.service;

import com.smartparking.smart_parking_management_system.allocation.events.VehicleSlotAllocatedEvent;
import com.smartparking.smart_parking_management_system.billing.event.BillingprocessedExitEvent;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class NotifcationService {

    @EventListener
    public void sendNotificationOnVehicleSlotAllot(VehicleSlotAllocatedEvent event) {
        // Simulate sending a notification (e.g., email, SMS, push notification)
        String message = String.format("Vehicle %s has been allocated to slot %s", event.vehicleNumber(),
                event.slotNumber());
        log.info("Notification sent: {}", message);
    }

    @EventListener
    public void sendNotificationOnVehicleExit(BillingprocessedExitEvent event) {
        // Simulate sending a notification (e.g., email, SMS, push notification)
        String message = String.format("Vehicle %s has exited from slot %s", event.vehicleNumber(),
                event.slotNumber());
        log.info("Notification sent: {}", message);
    }

}
