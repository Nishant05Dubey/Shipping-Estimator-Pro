package com.jumbotail.shipping.service.strategy;

import org.springframework.stereotype.Component;

@Component
public class AeroplaneStrategy implements TransportModeStrategy {

    private static final double RATE_PER_KM_PER_KG = 1.0;

    @Override
    public double calculateCost(double distanceInKm, double weightInKg) {
        return distanceInKm * weightInKg * RATE_PER_KM_PER_KG;
    }

    @Override
    public String getModeName() {
        return "Aeroplane";
    }
}
