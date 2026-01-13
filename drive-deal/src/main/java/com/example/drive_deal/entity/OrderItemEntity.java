// OrderItemEntity.java
package com.example.drive_deal.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;

@Entity
@Table(name = "order_items")
@Data
public class OrderItemEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private OrderEntity order;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vehicle_id", nullable = false)
    private VehicleEntity vehicle;
    
    @Column(nullable = false)
    private Integer quantity = 1;
    
    @Column(precision = 19, scale = 2, nullable = false)
    private BigDecimal unitPrice;
    
    // Assure la synchronisation du prix
    @PrePersist
    @PreUpdate
    private void setUnitPriceFromVehicle() {
        if (this.unitPrice == null && this.vehicle != null) {
            this.unitPrice = this.vehicle.getPrice();
        }
    }
}