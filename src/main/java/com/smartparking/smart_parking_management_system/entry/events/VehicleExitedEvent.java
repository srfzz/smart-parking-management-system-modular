package com.smartparking.smart_parking_management_system.entry.events;

import lombok.Builder;

@Builder
public record VehicleExitedEvent(String vehicleNumber) {

}
