package com.parkingSystem.Parking.Management.System.elastic;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(indexName = "vehicles")
public class VehicleDocument {

    @Id
    private Long id;

    private String vehicleNo;
    private String vehicleType;
    private String status;
    private Double billAmount;
}