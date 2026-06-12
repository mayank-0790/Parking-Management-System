package com.parkingSystem.Parking.Management.System.service;

import com.parkingSystem.Parking.Management.System.Entity.Vehicle;
import com.parkingSystem.Parking.Management.System.Repository.VehicleRepository;
import com.parkingSystem.Parking.Management.System.dto.VehicleEntryRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class VehicleService {

    @Autowired
    private VehicleRepository vehicleRepository;

    public Vehicle addVehicle(Vehicle vehicle){
        return vehicleRepository.save(vehicle);
    }

    public Vehicle vehicleEntry(VehicleEntryRequest request) {

        Vehicle vehicle = new Vehicle();

        vehicle.setVehicleNo(request.getVehicleNo());
        vehicle.setVehicleType(request.getVehicleType());

        vehicle.setEntryTime(LocalDateTime.now());
        vehicle.setStatus("PARKED");
        vehicle.setBillAmount(0.0);

        return vehicleRepository.save(vehicle);
    }

    public Vehicle vehicleExit(Long id) {

        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Vehicle not found"));

        vehicle.setExitTime(LocalDateTime.now());

        long minutes = Math.max(
                1,
                Duration.between(
                        vehicle.getEntryTime(),
                        vehicle.getExitTime()
                ).toMinutes()
        );

        double bill = minutes * 10;

        vehicle.setBillAmount(bill);
        vehicle.setStatus("LEFT");

        return vehicleRepository.save(vehicle);
    }

    public List<Vehicle> getCurrentVehicles() {
        return vehicleRepository.findByStatus("PARKED");
    }
    public List<Vehicle> getVehicleHistory() {
        return vehicleRepository.findByStatus("LEFT");
    }

    public Double getTotalRevenue() {

        return vehicleRepository.findByStatus("LEFT")
                .stream()
                .mapToDouble(Vehicle::getBillAmount)
                .sum();
    }

}
