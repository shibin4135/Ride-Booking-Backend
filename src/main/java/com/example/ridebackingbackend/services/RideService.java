package com.example.ridebackingbackend.services;

import com.example.ridebackingbackend.dto.*;
import com.example.ridebackingbackend.entity.*;
import com.example.ridebackingbackend.exception.*;
import com.example.ridebackingbackend.repositories.*;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class RideService {

    private final RideRepository rideRepository;
    private final UserRepository userRepository;
    private final DriverRepository driverRepository;
    private final RedisTemplate<String, Object> redisTemplate;

    private RideResponseDTO mapToDTO(Ride ride) {
        return new RideResponseDTO(
                ride.getId(),
                ride.getUser().getId(),
                ride.getDriver() != null ? ride.getDriver().getId() : null,
                ride.getStatus(),
                ride.getFare()
        );
    }

    @PostConstruct
    public void init() {
        new Thread(() -> {
            try {
                Thread.sleep(10000); // wait for Redis

                redisTemplate.delete("available_drivers");

                driverRepository.findAll().forEach(driver -> {
                    if (driver.isAvailable()) {
                        redisTemplate.opsForList()
                                .leftPush("available_drivers", driver.getId());
                    }
                });

                log.info("Redis initialized");

            } catch (Exception e) {
                log.error("Redis failed: {}", e.getMessage());
            }
        }).start();
    }

    @Transactional
    public RideResponseDTO requestRide(RideRequestDTO dto) {

        log.info("Requesting ride for user {}", dto.getUserId());

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Object value = redisTemplate.opsForList()
                .rightPop("available_drivers");

        if (value == null) {
            throw new DriverNotAvailableException("No drivers available");
        }

        Long driverId = Long.valueOf(value.toString());

        Driver driver = driverRepository.findById(driverId)
                .orElseThrow(() -> new RuntimeException("Driver not found"));

        if (!driver.isAvailable()) {
            throw new DriverNotAvailableException("Driver already assigned");
        }

        driver.setAvailable(false);
        driverRepository.save(driver);

        Ride ride = new Ride();
        ride.setUser(user);
        ride.setDriver(driver);
        ride.setStatus(RideStatus.ACCEPTED);
        ride.setPickupLocation(dto.getPickupLocation());
        ride.setDropLocation(dto.getDropLocation());

        return mapToDTO(rideRepository.save(ride));
    }


    public RideResponseDTO startRide(Long id) {

        Ride ride = rideRepository.findById(id)
                .orElseThrow(() -> new RideNotFoundException("Ride not found"));

        if (ride.getStatus() != RideStatus.ACCEPTED) {
            throw new RuntimeException("Ride must be ACCEPTED to start");
        }

        ride.setStatus(RideStatus.STARTED);
        return mapToDTO(rideRepository.save(ride));
    }


    @Transactional
    public RideResponseDTO endRide(Long id) {

        Ride ride = rideRepository.findById(id)
                .orElseThrow(() -> new RideNotFoundException("Ride not found"));

        if (ride.getStatus() != RideStatus.STARTED) {
            throw new RuntimeException("Ride must be STARTED to end");
        }

        ride.setStatus(RideStatus.COMPLETED);
        ride.setFare(100.0);

        Driver driver = ride.getDriver();
        driver.setAvailable(true);
        driverRepository.save(driver);

        redisTemplate.opsForList()
                .leftPush("available_drivers", driver.getId());

        log.info("Ride {} completed", id);

        return mapToDTO(rideRepository.save(ride));
    }

    public RideResponseDTO getRide(Long id) {
        Ride ride = rideRepository.findById(id)
                .orElseThrow(() -> new RideNotFoundException("Ride not found"));

        return mapToDTO(ride);
    }
}