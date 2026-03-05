package com.smartparking.smart_parking_management_system.entry.events;

import java.time.LocalDateTime;

import lombok.Builder;

@Builder
public record VehicleEnteredEvent(String vehicleNumber, LocalDateTime entryTime) {

}
