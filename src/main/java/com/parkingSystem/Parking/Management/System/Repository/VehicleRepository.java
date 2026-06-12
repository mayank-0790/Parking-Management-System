package com.parkingSystem.Parking.Management.System.Repository;

import com.parkingSystem.Parking.Management.System.Entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VehicleRepository
        extends JpaRepository<Vehicle, Long> {

    List<Vehicle> findByStatus(String status);
}