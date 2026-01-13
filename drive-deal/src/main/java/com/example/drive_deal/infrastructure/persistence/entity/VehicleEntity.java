package com.example.drive_deal.infrastructure.persistence.entity;

import com.example.drive_deal.domain.vehicle.model.EnergyType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "vehicles")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class VehicleEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String model;
    
    @Column(nullable = false)
    private String brand;
    
    @Column(nullable = false)
    private Double price;
    
    @Column(nullable = false)
    private Integer year;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EnergyType energyType;
    
    @Column(nullable = false)
    private String vehicleType; // "AUTOMOBILE" ou "SCOOTER"
    
    @Column(nullable = false)
    private Integer stockQuantity;
    
    // Champs spécifiques à Automobile
    private Integer doors;
    private String transmission;
    private Boolean hasAirConditioning;
    
    // Champs spécifiques à Scooter
    private Integer engineCapacity;
    private Boolean hasTopCase;
    private String suspensionType;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}