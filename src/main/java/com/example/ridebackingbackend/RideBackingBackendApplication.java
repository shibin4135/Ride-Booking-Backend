package com.example.ridebackingbackend;

import com.example.ridebackingbackend.entity.Driver;
import com.example.ridebackingbackend.entity.User;
import com.example.ridebackingbackend.repositories.DriverRepository;
import com.example.ridebackingbackend.repositories.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class RideBackingBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(RideBackingBackendApplication.class, args);
    }

    @Bean
    public CommandLineRunner initData(
            UserRepository userRepository,
            DriverRepository driverRepository) {

        return args -> {

            if (userRepository.count() == 0) {
                User user = new User();
                user.setName("Test User");
                user.setPhone("1234567890");
                userRepository.save(user);
            }

            if (driverRepository.count() == 0) {
                Driver driver = new Driver();
                driver.setName("Fast Driver");
                driver.setVehicleNumber("ABC-123");
                driver.setAvailable(true);
                driverRepository.save(driver);
            }
        };
    }
}