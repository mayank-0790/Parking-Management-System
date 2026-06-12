package com.parkingSystem.Parking.Management.System.controller;


import com.parkingSystem.Parking.Management.System.Entity.Vehicle;
import com.parkingSystem.Parking.Management.System.dto.VehicleEntryRequest;
import com.parkingSystem.Parking.Management.System.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    @Autowired
    private VehicleService vehicleService;

    @PostMapping("/entry")
    public Vehicle entry(
            @RequestBody VehicleEntryRequest request) {

        return vehicleService.vehicleEntry(request);
    }

    @PutMapping("/exit/{id}")
    public Vehicle exit(@PathVariable Long id) {
        return vehicleService.vehicleExit(id);
    }
}
