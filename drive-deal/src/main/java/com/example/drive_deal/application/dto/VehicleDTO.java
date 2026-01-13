package com.example.drive_deal.application.dto;

import com.example.drive_deal.domain.vehicle.model.EnergyType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VehicleDTO {
    private Long id;
    private String model;
    private String brand;
    private Double price;
    private Integer year;
    private EnergyType energyType;
    private String vehicleType; // "AUTOMOBILE" ou "SCOOTER"
    private Integer stockQuantity;
    private String description;
    
    // Champs spécifiques à Automobile
    private Integer doors;
    private String transmission;
    private Boolean hasAirConditioning;
    
    // Champs spécifiques à Scooter
    private Integer engineCapacity;
    private Boolean hasTopCase;
    private String suspensionType;
}