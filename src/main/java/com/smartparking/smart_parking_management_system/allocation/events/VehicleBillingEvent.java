package com.smartparking.smart_parking_management_system.allocation.events;

import lombok.Builder;

@Builder

public record VehicleBillingEvent(String vehicleNumber, String slotNumber) {

}
