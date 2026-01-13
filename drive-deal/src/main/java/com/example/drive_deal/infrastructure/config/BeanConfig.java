package com.example.drive_deal.infrastructure.config;

import com.example.drive_deal.domain.vehicle.factory.*;
import com.example.drive_deal.domain.vehicle.model.EnergyType;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;

@Configuration
public class BeanConfig {

    @Bean
    public VehicleFactory gasVehicleFactory() {
        return new GasVehicleFactory();
    }

    @Bean
    public VehicleFactory electricVehicleFactory() {
        return new ElectricVehicleFactory();
    }

    @Bean
    public VehicleFactoryManager vehicleFactoryManager(
            VehicleFactory gasVehicleFactory,
            VehicleFactory electricVehicleFactory
    ) {
        return new VehicleFactoryManager(
                Map.of(
                        EnergyType.GASOLINE, gasVehicleFactory,
                        EnergyType.ELECTRIC, electricVehicleFactory
                )
        );
    }
}
