package com.jumbotail.shipping.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ShippingChargeRequest {
    @NotNull(message = "Seller ID cannot be null")
    private Long sellerId;

    @NotNull(message = "Customer ID cannot be null")
    private Long customerId;

    @NotNull(message = "Product ID cannot be null")
    private Long productId;

    @NotNull(message = "Delivery speed cannot be null")
    private String deliverySpeed; // STANDARD or EXPRESS
}
