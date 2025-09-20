package com.example.mybackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.mybackend.model.Vehicle;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
}
