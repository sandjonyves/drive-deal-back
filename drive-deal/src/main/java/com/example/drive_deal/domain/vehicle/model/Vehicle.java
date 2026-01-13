package com.example.drive_deal.domain.vehicle.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public abstract class Vehicle {
    private Long id;
    private String model;
    private String brand;
    private Double price;
    private Integer year;
    private EnergyType energyType;
    private Integer stockQuantity;
    
    public abstract String getDescription();
    public abstract String getVehicleType();
    
    public void displayInfo() {
        System.out.println("Vehicle: " + getDescription());
        System.out.println("Type: " + getVehicleType());
        System.out.println("Price: $" + price);
        System.out.println("Energy: " + energyType);
    }
}