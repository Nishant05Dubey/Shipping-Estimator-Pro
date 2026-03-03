package com.jumbotail.shipping.controller;

import com.jumbotail.shipping.dto.CalculatedShippingResponse;
import com.jumbotail.shipping.dto.ShippingChargeOnlyResponse;
import com.jumbotail.shipping.dto.ShippingChargeRequest;
import com.jumbotail.shipping.service.ShippingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/shipping-charge")
@RequiredArgsConstructor
@Tag(name = "Shipping", description = "Shipping Charge Estimator Operations")
public class ShippingController {

    private final ShippingService shippingService;

    @GetMapping
    @Operation(summary = "Calculate shipping cost for a given warehouse and customer")
    public ResponseEntity<ShippingChargeOnlyResponse> getShippingCharge(
            @RequestParam Long warehouseId,
            @RequestParam Long customerId,
            @RequestParam Long productId,
            @RequestParam String deliverySpeed) {

        ShippingChargeOnlyResponse response = shippingService.calculateShipping(warehouseId, customerId, productId,
                deliverySpeed);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/calculate")
    @Operation(summary = "Automatically calculate shipping cost finding the nearest warehouse")
    public ResponseEntity<CalculatedShippingResponse> calculateShippingChargeAuto(
            @Valid @RequestBody ShippingChargeRequest request) {

        CalculatedShippingResponse response = shippingService.calculateShippingAuto(request);
        return ResponseEntity.ok(response);
    }
}
