package com.parkingSystem.Parking.Management.System.Repository;

import com.parkingSystem.Parking.Management.System.elastic.VehicleDocument;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

public interface VehicleElasticRepository
        extends ElasticsearchRepository<VehicleDocument, Long> {
}