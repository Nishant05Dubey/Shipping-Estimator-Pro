package com.jumbotail.shipping.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ShippingChargeResponse {
    private double totalCost;
    private double distanceInKm;
    private String transportMode;
    private String deliverySpeed;
    private double baseCost;
    private double weightCost;
    private double transportCost;
    private WarehouseDto selectedWarehouse;
}
