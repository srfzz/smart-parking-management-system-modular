package com.smartparking.smart_parking_management_system.allocation.events;

import lombok.Builder;

@Builder
public record VehicleSlotAllocatedEvent(String vehicleNumber, String slotNumber) {

}
