package com.jumbotail.shipping.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CalculatedShippingResponse {
    private double shippingCharge;
    private NearestWarehouseResponse nearestWarehouse;
}
