package com.smartparking.smart_parking_management_system.entry.services;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class ExitServiceTest {

    @Autowired
    private ExitService exitService;

    @Test
    void testVehicleExit() {
        exitService.vehicleExit("TEST-1234");

    }
}
