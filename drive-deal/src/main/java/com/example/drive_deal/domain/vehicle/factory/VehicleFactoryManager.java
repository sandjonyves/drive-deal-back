package com.example.drive_deal.domain.vehicle.factory;

import com.example.drive_deal.domain.vehicle.model.EnergyType;

import java.util.Map;

public class VehicleFactoryManager {

    private final Map<EnergyType, VehicleFactory> factories;

    public VehicleFactoryManager(Map<EnergyType, VehicleFactory> factories) {
        this.factories = factories;
    }

    public VehicleFactory getFactory(EnergyType energyType) {
        VehicleFactory factory = factories.get(energyType);

        if (factory == null) {
            throw new IllegalArgumentException(
                "No VehicleFactory found for energy type: " + energyType
            );
        }
        return factory;
    }

    public VehicleFactory getFactory(String energyTypeStr) {
        return getFactory(EnergyType.valueOf(energyTypeStr.toUpperCase()));
    }
}
