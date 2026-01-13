package com.example.drive_deal.domain.vehicle.factory;

import com.example.drive_deal.domain.vehicle.model.Automobile;
import com.example.drive_deal.domain.vehicle.model.Scooter;
import com.example.drive_deal.domain.vehicle.model.EnergyType;
// import org.springframework.stereotype.Component;

// @Component
public class GasVehicleFactory implements VehicleFactory {
    
    @Override
    public Automobile createAutomobile(String model, String brand, Double price, Integer year) {
        Automobile automobile = new Automobile();
        automobile.setModel(model);
        automobile.setBrand(brand);
        automobile.setPrice(price);
        automobile.setYear(year);
        automobile.setEnergyType(EnergyType.GASOLINE);
        automobile.setStockQuantity(10); // Stock par défaut
        automobile.setDoors(5);
        automobile.setTransmission("Manual");
        automobile.setHasAirConditioning(true);
        return automobile;
    }
    
    @Override
    public Scooter createScooter(String model, String brand, Double price, Integer year) {
        Scooter scooter = new Scooter();
        scooter.setModel(model);
        scooter.setBrand(brand);
        scooter.setPrice(price);
        scooter.setYear(year);
        scooter.setEnergyType(EnergyType.GASOLINE);
        scooter.setStockQuantity(15);
        scooter.setEngineCapacity(125);
        scooter.setHasTopCase(true);
        scooter.setSuspensionType("Telescopic");
        return scooter;
    }
    
    @Override
    public EnergyType getEnergyType() {
        return EnergyType.GASOLINE;
    }
}