package com.parkingSystem.Parking.Management.System.Entity;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "vehicles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String vehicleNo;

    private String vehicleType;

    private LocalDateTime entryTime;

    private LocalDateTime exitTime;

    private String status;

    private Double billAmount;

    private Long allowedBy;
}