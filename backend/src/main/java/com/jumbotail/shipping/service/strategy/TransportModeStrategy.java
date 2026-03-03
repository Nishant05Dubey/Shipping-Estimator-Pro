package com.jumbotail.shipping.service.strategy;

public interface TransportModeStrategy {

    /**
     * Calculates the transport cost based on distance and weight.
     * 
     * @param distanceInKm The distance in kilometers.
     * @param weightInKg   The weight in kilograms.
     * @return The calculated cost in rupees.
     */
    double calculateCost(double distanceInKm, double weightInKg);

    /**
     * Returns the name of the transport mode.
     * 
     * @return String representing transport mode name.
     */
    String getModeName();
}
