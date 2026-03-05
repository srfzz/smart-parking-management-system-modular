package com.smartparking.smart_parking_management_system.entry.services;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class EntryServiceTest {
    @Autowired
    private EntryService entryService;

    @Test
    void testVehicleEntry() {
        entryService.vehicleEntry("TEST-1234");
    }
}
