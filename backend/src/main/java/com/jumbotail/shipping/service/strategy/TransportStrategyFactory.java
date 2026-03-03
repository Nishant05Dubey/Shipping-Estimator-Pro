package com.jumbotail.shipping.service.strategy;

import org.springframework.stereotype.Component;

@Component
public class TransportStrategyFactory {

    private final MiniVanStrategy miniVanStrategy;
    private final TruckStrategy truckStrategy;
    private final AeroplaneStrategy aeroplaneStrategy;

    public TransportStrategyFactory(MiniVanStrategy miniVanStrategy,
            TruckStrategy truckStrategy,
            AeroplaneStrategy aeroplaneStrategy) {
        this.miniVanStrategy = miniVanStrategy;
        this.truckStrategy = truckStrategy;
        this.aeroplaneStrategy = aeroplaneStrategy;
    }

    public TransportModeStrategy getStrategyForDistance(double distanceInKm) {
        if (distanceInKm < 100) {
            return miniVanStrategy;
        } else if (distanceInKm < 500) {
            return truckStrategy;
        } else {
            return aeroplaneStrategy;
        }
    }
}
