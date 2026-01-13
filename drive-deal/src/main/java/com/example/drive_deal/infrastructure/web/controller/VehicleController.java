package com.example.drive_deal.infrastructure.web.controller;

import com.example.drive_deal.application.dto.CreateVehicleRequest;
import com.example.drive_deal.application.dto.VehicleDTO;
import com.example.drive_deal.application.service.VehicleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/vehicles")
@Tag(name = "Vehicles", description = "Vehicle management endpoints")
public class VehicleController {
    
    private final VehicleService vehicleService;
    
    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }
    
    @PostMapping
    @Operation(summary = "Create a new vehicle")
    public ResponseEntity<VehicleDTO> createVehicle(@Valid @RequestBody CreateVehicleRequest request) {
        VehicleDTO vehicle = vehicleService.createVehicle(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(vehicle);
    }
    
    @GetMapping
    @Operation(summary = "Get all vehicles")
    public ResponseEntity<List<VehicleDTO>> getAllVehicles() {
        List<VehicleDTO> vehicles = vehicleService.getAllVehicles();
        return ResponseEntity.ok(vehicles);
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Get vehicle by ID")
    public ResponseEntity<VehicleDTO> getVehicleById(@PathVariable Long id) {
        VehicleDTO vehicle = vehicleService.getVehicleById(id);
        return ResponseEntity.ok(vehicle);
    }
    
    @GetMapping("/energy/{energyType}")
    @Operation(summary = "Get vehicles by energy type")
    public ResponseEntity<List<VehicleDTO>> getVehiclesByEnergyType(
            @PathVariable String energyType) {
        List<VehicleDTO> vehicles = vehicleService.getVehiclesByEnergyType(energyType);
        return ResponseEntity.ok(vehicles);
    }
    
    @GetMapping("/type/{vehicleType}")
    @Operation(summary = "Get vehicles by type")
    public ResponseEntity<List<VehicleDTO>> getVehiclesByType(
            @PathVariable String vehicleType) {
        List<VehicleDTO> vehicles = vehicleService.getVehiclesByType(vehicleType);
        return ResponseEntity.ok(vehicles);
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a vehicle")
    public ResponseEntity<Void> deleteVehicle(@PathVariable Long id) {
        vehicleService.deleteVehicle(id);
        return ResponseEntity.noContent().build();
    }
    
    @PatchMapping("/{id}/stock")
    @Operation(summary = "Update vehicle stock quantity")
    public ResponseEntity<VehicleDTO> updateStock(
            @PathVariable Long id,
            @RequestParam Integer stock) {
        VehicleDTO updatedVehicle = vehicleService.updateStock(id, stock);
        return ResponseEntity.ok(updatedVehicle);
    }
}