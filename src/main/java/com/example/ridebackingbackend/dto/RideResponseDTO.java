package com.example.ridebackingbackend.dto;

import com.example.ridebackingbackend.entity.RideStatus;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RideResponseDTO {

    private Long rideId;
    private Long userId;
    private Long driverId;
    private RideStatus status;
    private Double fare;
}
