package com.example.ridebackingbackend.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "rides")
public class Ride {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User user;

    @ManyToOne
    private Driver driver;

    @Enumerated(EnumType.STRING)
    private RideStatus status;

    private String pickupLocation;
    private String dropLocation;

    private Double fare;

    @Version
    private Long version;
}
