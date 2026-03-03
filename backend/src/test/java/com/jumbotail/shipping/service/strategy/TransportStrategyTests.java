package com.jumbotail.shipping.service.strategy;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TransportStrategyTests {

    @Test
    void testMiniVanStrategy() {
        MiniVanStrategy strategy = new MiniVanStrategy();
        double cost = strategy.calculateCost(50, 10);
        assertEquals(1500.0, cost, 0.01);
        assertEquals("Mini Van", strategy.getModeName());
    }

    @Test
    void testTruckStrategy() {
        TruckStrategy strategy = new TruckStrategy();
        double cost = strategy.calculateCost(150, 20);
        assertEquals(6000.0, cost, 0.01);
        assertEquals("Truck", strategy.getModeName());
    }

    @Test
    void testAeroplaneStrategy() {
        AeroplaneStrategy strategy = new AeroplaneStrategy();
        double cost = strategy.calculateCost(600, 5);
        assertEquals(3000.0, cost, 0.01);
        assertEquals("Aeroplane", strategy.getModeName());
    }

    @Test
    void testTransportStrategyFactory() {
        TransportStrategyFactory factory = new TransportStrategyFactory(
                new MiniVanStrategy(), new TruckStrategy(), new AeroplaneStrategy());

        assertEquals("Mini Van", factory.getStrategyForDistance(50).getModeName());
        assertEquals("Truck", factory.getStrategyForDistance(150).getModeName());
        assertEquals("Aeroplane", factory.getStrategyForDistance(600).getModeName());
    }
}
