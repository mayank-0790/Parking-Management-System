package com.parkingSystem.Parking.Management.System.service;

import com.parkingSystem.Parking.Management.System.Entity.Vehicle;
import com.parkingSystem.Parking.Management.System.Repository.VehicleRepository;
import com.parkingSystem.Parking.Management.System.elastic.VehicleDocument;
import com.parkingSystem.Parking.Management.System.Repository.VehicleElasticRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ElasticService {

    @Autowired
    private VehicleRepository vehicleRepository;

    @Autowired
    private VehicleElasticRepository vehicleElasticRepository;

    public String syncVehicles() {

        List<Vehicle> vehicles = vehicleRepository.findAll();

        for (Vehicle vehicle : vehicles) {

            VehicleDocument document =
                    new VehicleDocument();

            document.setId(vehicle.getId());
            document.setVehicleNo(vehicle.getVehicleNo());
            document.setVehicleType(vehicle.getVehicleType());
            document.setStatus(vehicle.getStatus());
            document.setBillAmount(vehicle.getBillAmount());

            vehicleElasticRepository.save(document);
        }

        return "Sync Completed";
    }
}