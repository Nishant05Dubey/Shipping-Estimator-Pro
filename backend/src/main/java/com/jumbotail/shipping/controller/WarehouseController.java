package com.jumbotail.shipping.controller;

import com.jumbotail.shipping.dto.LocationDto;
import com.jumbotail.shipping.dto.NearestWarehouseResponse;
import com.jumbotail.shipping.model.Warehouse;
import com.jumbotail.shipping.service.WarehouseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/warehouse")
@RequiredArgsConstructor
@Tag(name = "Warehouse", description = "Warehouse Operations")
public class WarehouseController {

    private final WarehouseService warehouseService;

    @GetMapping("/nearest")
    @Operation(summary = "Find the nearest warehouse for a seller")
    public ResponseEntity<NearestWarehouseResponse> getNearestWarehouse(
            @RequestParam Long sellerId,
            @RequestParam(required = false) Long productId) {

        Warehouse nearest = warehouseService.findNearestWarehouse(sellerId);

        LocationDto loc = LocationDto.builder()
                .lat(nearest.getLatitude())
                .lng(nearest.getLongitude())
                .build();

        NearestWarehouseResponse response = NearestWarehouseResponse.builder()
                .warehouseId(nearest.getId())
                .warehouseLocation(loc)
                .build();

        return ResponseEntity.ok(response);
    }
}
