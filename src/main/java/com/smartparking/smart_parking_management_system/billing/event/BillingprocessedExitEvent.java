package com.smartparking.smart_parking_management_system.billing.event;

import lombok.Builder;

@Builder
public record BillingprocessedExitEvent(String vehicleNumber, String slotNumber) {

}
