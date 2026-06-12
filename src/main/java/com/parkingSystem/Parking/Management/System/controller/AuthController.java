package com.parkingSystem.Parking.Management.System.controller;

import com.parkingSystem.Parking.Management.System.dto.RegisterRequest;
import com.parkingSystem.Parking.Management.System.Entity.User;
import com.parkingSystem.Parking.Management.System.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public User register(@RequestBody RegisterRequest request) {
        return authService.register(request);
    }
}