package com.example.drive_deal.domain.vehicle.model;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class Automobile extends Vehicle {
    private Integer doors;
    private String transmission;
    private Boolean hasAirConditioning;
    
    @Override
    public String getDescription() {
        return String.format("%s %s (%d) - %d doors, %s transmission", 
            getBrand(), getModel(), getYear(), doors, transmission);
    }
    
    @Override
    public String getVehicleType() {
        return "AUTOMOBILE";
    }
}