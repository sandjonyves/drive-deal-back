package com.example.drive_deal.domain.vehicle.factory;

import com.example.drive_deal.domain.vehicle.model.Automobile;
import com.example.drive_deal.domain.vehicle.model.Scooter;
import com.example.drive_deal.domain.vehicle.model.EnergyType;

public interface VehicleFactory {
    Automobile createAutomobile(String model, String brand, Double price, Integer year);
    Scooter createScooter(String model, String brand, Double price, Integer year);
    EnergyType getEnergyType();
}