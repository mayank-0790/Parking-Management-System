package com.parkingSystem.Parking.Management.System.controller;

import com.parkingSystem.Parking.Management.System.service.ElasticService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/elastic")
public class ElasticController {

    @Autowired
    private ElasticService elasticService;

    @PostMapping("/sync")
    public String syncVehicles() {
        return elasticService.syncVehicles();
    }
}