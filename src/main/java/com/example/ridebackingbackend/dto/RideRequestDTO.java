package com.example.ridebackingbackend.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RideRequestDTO {
    private Long userId;
    private String pickupLocation;
    private String dropLocation;
}
