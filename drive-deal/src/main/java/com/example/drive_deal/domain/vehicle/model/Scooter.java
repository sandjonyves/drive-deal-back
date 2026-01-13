package com.example.drive_deal.domain.vehicle.model;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class Scooter extends Vehicle {
    private Integer engineCapacity; // en cm³
    private Boolean hasTopCase;
    private String suspensionType;
    
    @Override
    public String getDescription() {
        return String.format("%s %s (%d) - %dcc, %s suspension", 
            getBrand(), getModel(), getYear(), engineCapacity, suspensionType);
    }
    
    @Override
    public String getVehicleType() {
        return "SCOOTER";
    }
}