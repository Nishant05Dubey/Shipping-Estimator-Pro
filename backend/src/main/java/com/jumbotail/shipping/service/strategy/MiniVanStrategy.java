package com.jumbotail.shipping.service.strategy;

import org.springframework.stereotype.Component;

@Component
public class MiniVanStrategy implements TransportModeStrategy {

    private static final double RATE_PER_KM_PER_KG = 3.0;

    @Override
    public double calculateCost(double distanceInKm, double weightInKg) {
        return distanceInKm * weightInKg * RATE_PER_KM_PER_KG;
    }

    @Override
    public String getModeName() {
        return "Mini Van";
    }
}
