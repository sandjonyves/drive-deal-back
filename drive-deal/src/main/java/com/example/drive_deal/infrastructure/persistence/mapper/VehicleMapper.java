package com.example.drive_deal.infrastructure.persistence.mapper;

import com.example.drive_deal.domain.vehicle.model.Automobile;
import com.example.drive_deal.domain.vehicle.model.Scooter;
import com.example.drive_deal.domain.vehicle.model.Vehicle;
import com.example.drive_deal.infrastructure.persistence.entity.VehicleEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface VehicleMapper {
    
    VehicleMapper INSTANCE = Mappers.getMapper(VehicleMapper.class);
    
    // VehicleEntity to Vehicle
    default Vehicle toDomain(VehicleEntity entity) {
        if (entity == null) {
            return null;
        }
        
        if ("AUTOMOBILE".equals(entity.getVehicleType())) {
            return toAutomobile(entity);
        } else if ("SCOOTER".equals(entity.getVehicleType())) {
            return toScooter(entity);
        }
        
        throw new IllegalArgumentException("Unknown vehicle type: " + entity.getVehicleType());
    }
    
    @Mapping(target = "vehicleType", ignore = true)
    Automobile toAutomobile(VehicleEntity entity);
    
    @Mapping(target = "vehicleType", ignore = true)
    Scooter toScooter(VehicleEntity entity);
    
    // Vehicle to VehicleEntity
    default VehicleEntity toEntity(Vehicle vehicle) {
        if (vehicle == null) {
            return null;
        }
        
        VehicleEntity entity = new VehicleEntity();
        entity.setId(vehicle.getId());
        entity.setModel(vehicle.getModel());
        entity.setBrand(vehicle.getBrand());
        entity.setPrice(vehicle.getPrice());
        entity.setYear(vehicle.getYear());
        entity.setEnergyType(vehicle.getEnergyType());
        entity.setStockQuantity(vehicle.getStockQuantity());
        entity.setVehicleType(vehicle.getVehicleType());
        
        if (vehicle instanceof Automobile) {
            Automobile auto = (Automobile) vehicle;
            entity.setDoors(auto.getDoors());
            entity.setTransmission(auto.getTransmission());
            entity.setHasAirConditioning(auto.getHasAirConditioning());
        } else if (vehicle instanceof Scooter) {
            Scooter scooter = (Scooter) vehicle;
            entity.setEngineCapacity(scooter.getEngineCapacity());
            entity.setHasTopCase(scooter.getHasTopCase());
            entity.setSuspensionType(scooter.getSuspensionType());
        }
        
        return entity;
    }
}