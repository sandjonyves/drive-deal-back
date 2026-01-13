package com.example.drive_deal.domain.vehicle.repository;

import com.example.drive_deal.domain.vehicle.model.Vehicle;
import com.example.drive_deal.domain.vehicle.model.EnergyType;
import com.example.drive_deal.infrastructure.persistence.entity.VehicleEntity;
import com.example.drive_deal.infrastructure.persistence.mapper.VehicleMapper;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class VehicleRepositoryImpl implements VehicleRepository {
    
    private final JpaVehicleRepository jpaRepository;
    private final VehicleMapper mapper;
    
    public VehicleRepositoryImpl(JpaVehicleRepository jpaRepository, VehicleMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }
    
    @Override
    public Vehicle save(Vehicle vehicle) {
        VehicleEntity entity = mapper.toEntity(vehicle);
        VehicleEntity savedEntity = jpaRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }
    
    @Override
    public Optional<Vehicle> findById(Long id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }
    
    @Override
    public List<Vehicle> findAll() {
        return jpaRepository.findAll()
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Vehicle> findByEnergyType(EnergyType energyType) {
        return jpaRepository.findByEnergyType(energyType)
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }
    
    @Override
    public List<Vehicle> findByVehicleType(String vehicleType) {
        return jpaRepository.findByVehicleType(vehicleType)
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }
    
    @Override
    public void deleteById(Long id) {
        jpaRepository.deleteById(id);
    }
    
    @Override
    public boolean existsById(Long id) {
        return jpaRepository.existsById(id);
    }
}

// Interface JPA interne
interface JpaVehicleRepository extends JpaRepository<VehicleEntity, Long> {
    List<VehicleEntity> findByEnergyType(EnergyType energyType);
    List<VehicleEntity> findByVehicleType(String vehicleType);
}