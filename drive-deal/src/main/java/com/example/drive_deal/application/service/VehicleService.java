package com.example.drive_deal.application.service;

import com.example.drive_deal.application.dto.CreateVehicleRequest;
import com.example.drive_deal.application.dto.VehicleDTO;
import com.example.drive_deal.domain.vehicle.factory.VehicleFactory;
import com.example.drive_deal.domain.vehicle.factory.VehicleFactoryManager;
import com.example.drive_deal.domain.vehicle.model.Automobile;
import com.example.drive_deal.domain.vehicle.model.Scooter;
import com.example.drive_deal.domain.vehicle.model.Vehicle;
import com.example.drive_deal.domain.vehicle.repository.VehicleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class VehicleService {
    
    private final VehicleRepository vehicleRepository;
    private final VehicleFactoryManager factoryManager;
    
    public VehicleService(VehicleRepository vehicleRepository, VehicleFactoryManager factoryManager) {
        this.vehicleRepository = vehicleRepository;
        this.factoryManager = factoryManager;
    }
    
    public VehicleDTO createVehicle(CreateVehicleRequest request) {
        VehicleFactory factory = factoryManager.getFactory(request.getEnergyType());
        Vehicle vehicle;
        
        if ("AUTOMOBILE".equalsIgnoreCase(request.getVehicleType())) {
            Automobile automobile = factory.createAutomobile(
                request.getModel(), 
                request.getBrand(), 
                request.getPrice(), 
                request.getYear()
            );
            
            // Override default values if provided
            if (request.getDoors() != null) automobile.setDoors(request.getDoors());
            if (request.getTransmission() != null) automobile.setTransmission(request.getTransmission());
            if (request.getHasAirConditioning() != null) automobile.setHasAirConditioning(request.getHasAirConditioning());
            if (request.getStockQuantity() != null) automobile.setStockQuantity(request.getStockQuantity());
            
            vehicle = automobile;
            
        } else if ("SCOOTER".equalsIgnoreCase(request.getVehicleType())) {
            Scooter scooter = factory.createScooter(
                request.getModel(), 
                request.getBrand(), 
                request.getPrice(), 
                request.getYear()
            );
            
            // Override default values if provided
            if (request.getEngineCapacity() != null) scooter.setEngineCapacity(request.getEngineCapacity());
            if (request.getHasTopCase() != null) scooter.setHasTopCase(request.getHasTopCase());
            if (request.getSuspensionType() != null) scooter.setSuspensionType(request.getSuspensionType());
            if (request.getStockQuantity() != null) scooter.setStockQuantity(request.getStockQuantity());
            
            vehicle = scooter;
            
        } else {
            throw new IllegalArgumentException("Invalid vehicle type: " + request.getVehicleType());
        }
        
        Vehicle savedVehicle = vehicleRepository.save(vehicle);
        return toDTO(savedVehicle);
    }
    
    public List<VehicleDTO> getAllVehicles() {
        return vehicleRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public VehicleDTO getVehicleById(Long id) {
        return vehicleRepository.findById(id)
                .map(this::toDTO)
                .orElseThrow(() -> new RuntimeException("Vehicle not found with id: " + id));
    }
    
    public List<VehicleDTO> getVehiclesByEnergyType(String energyType) {
        return vehicleRepository.findByEnergyType(
                com.example.drive_deal.domain.vehicle.model.EnergyType.valueOf(energyType.toUpperCase()))
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public List<VehicleDTO> getVehiclesByType(String vehicleType) {
        return vehicleRepository.findByVehicleType(vehicleType.toUpperCase())
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }
    
    public void deleteVehicle(Long id) {
        if (!vehicleRepository.existsById(id)) {
            throw new RuntimeException("Vehicle not found with id: " + id);
        }
        vehicleRepository.deleteById(id);
    }
    
    public VehicleDTO updateStock(Long id, Integer newStockQuantity) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Vehicle not found with id: " + id));
        
        vehicle.setStockQuantity(newStockQuantity);
        Vehicle updatedVehicle = vehicleRepository.save(vehicle);
        return toDTO(updatedVehicle);
    }
    
    private VehicleDTO toDTO(Vehicle vehicle) {
        VehicleDTO dto = new VehicleDTO();
        dto.setId(vehicle.getId());
        dto.setModel(vehicle.getModel());
        dto.setBrand(vehicle.getBrand());
        dto.setPrice(vehicle.getPrice());
        dto.setYear(vehicle.getYear());
        dto.setEnergyType(vehicle.getEnergyType());
        dto.setVehicleType(vehicle.getVehicleType());
        dto.setStockQuantity(vehicle.getStockQuantity());
        dto.setDescription(vehicle.getDescription());
        
        if (vehicle instanceof Automobile) {
            Automobile auto = (Automobile) vehicle;
            dto.setDoors(auto.getDoors());
            dto.setTransmission(auto.getTransmission());
            dto.setHasAirConditioning(auto.getHasAirConditioning());
        } else if (vehicle instanceof Scooter) {
            Scooter scooter = (Scooter) vehicle;
            dto.setEngineCapacity(scooter.getEngineCapacity());
            dto.setHasTopCase(scooter.getHasTopCase());
            dto.setSuspensionType(scooter.getSuspensionType());
        }
        
        return dto;
    }
}