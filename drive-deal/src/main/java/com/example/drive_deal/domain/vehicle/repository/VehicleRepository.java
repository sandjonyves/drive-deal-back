package com.example.drive_deal.domain.vehicle.repository;

import com.example.drive_deal.domain.vehicle.model.Vehicle;
import com.example.drive_deal.domain.vehicle.model.EnergyType;

import java.util.List;
import java.util.Optional;

public interface VehicleRepository {
    Vehicle save(Vehicle vehicle);
    Optional<Vehicle> findById(Long id);
    List<Vehicle> findAll();
    List<Vehicle> findByEnergyType(EnergyType energyType);
    List<Vehicle> findByVehicleType(String vehicleType);
    void deleteById(Long id);
    boolean existsById(Long id);
}