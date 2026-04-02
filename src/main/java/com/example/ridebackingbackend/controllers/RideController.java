package com.example.ridebackingbackend.controllers;

import com.example.ridebackingbackend.dto.*;
import com.example.ridebackingbackend.services.RideService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/rides")
@RequiredArgsConstructor
public class RideController {

    private final RideService rideService;

    @PostMapping
    public RideResponseDTO requestRide(@Valid @RequestBody RideRequestDTO dto) {
        return rideService.requestRide(dto);
    }

    @PostMapping("/{id}/start")
    public RideResponseDTO startRide(@PathVariable Long id) {
        return rideService.startRide(id);
    }

    @PostMapping("/{id}/end")
    public RideResponseDTO endRide(@PathVariable Long id) {
        return rideService.endRide(id);
    }

    @GetMapping("/{id}")
    public RideResponseDTO getRide(@PathVariable Long id) {
        return rideService.getRide(id);
    }
}