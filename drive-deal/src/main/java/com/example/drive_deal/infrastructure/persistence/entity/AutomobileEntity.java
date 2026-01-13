package com.example.drive_deal.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@DiscriminatorValue("AUTOMOBILE")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AutomobileEntity extends VehicleEntity {
    
    @Column(name = "number_of_doors")
    private int numberOfDoors;
    
    @Column(name = "has_sunroof")
    private boolean hasSunroof;
}