package com.example.ridebackingbackend.repositories;

import com.example.ridebackingbackend.entity.Ride;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RideRepository extends JpaRepository<Ride, Long> {}