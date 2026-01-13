package com.example.drive_deal.application.dto;

import com.example.drive_deal.domain.vehicle.model.EnergyType;
import lombok.Data;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Data
public class CreateVehicleRequest {
    
    @NotBlank(message = "Model is required")
    private String model;
    
    @NotBlank(message = "Brand is required")
    private String brand;
    
    @NotNull(message = "Price is required")
    @Positive(message = "Price must be positive")
    private Double price;
    
    @NotNull(message = "Year is required")
    private Integer year;
    
    @NotNull(message = "Energy type is required")
    private EnergyType energyType;
    
    @NotBlank(message = "Vehicle type is required")
    private String vehicleType; // "AUTOMOBILE" ou "SCOOTER"
    
    // Champs optionnels avec valeurs par défaut
    private Integer stockQuantity = 10;
    
    // Champs spécifiques à Automobile
    private Integer doors = 5;
    private String transmission = "Manual";
    private Boolean hasAirConditioning = true;
    
    // Champs spécifiques à Scooter
    private Integer engineCapacity = 125;
    private Boolean hasTopCase = true;
    private String suspensionType = "Telescopic";
}