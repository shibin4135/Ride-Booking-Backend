package com.example.ridebackingbackend.repositories;

import com.example.ridebackingbackend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {}
