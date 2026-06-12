package com.parkingSystem.Parking.Management.System.controller;

import com.parkingSystem.Parking.Management.System.Entity.Vehicle;
import com.parkingSystem.Parking.Management.System.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private VehicleService vehicleService;

    @GetMapping("/current")
    public List<Vehicle> currentVehicles() {
        return vehicleService.getCurrentVehicles();
    }

    @GetMapping("/history")
    public List<Vehicle> history() {
        return vehicleService.getVehicleHistory();
    }

    @GetMapping("/revenue")
    public Double revenue() {
        return vehicleService.getTotalRevenue();
    }
}