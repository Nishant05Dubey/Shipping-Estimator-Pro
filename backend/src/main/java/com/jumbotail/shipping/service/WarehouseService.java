package com.jumbotail.shipping.service;

import com.jumbotail.shipping.exception.NoWarehouseFoundException;
import com.jumbotail.shipping.model.Seller;
import com.jumbotail.shipping.model.Warehouse;
import com.jumbotail.shipping.repository.SellerRepository;
import com.jumbotail.shipping.repository.WarehouseRepository;
import com.jumbotail.shipping.util.LocationUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WarehouseService {

    private final WarehouseRepository warehouseRepository;
    private final SellerRepository sellerRepository;

    /**
     * Finds the nearest warehouse to a seller.
     * 
     * @param sellerId The ID of the seller
     * @return The nearest Warehouse
     */
    public Warehouse findNearestWarehouse(Long sellerId) {
        Seller seller = sellerRepository.findById(sellerId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid Seller ID"));

        List<Warehouse> warehouses = warehouseRepository.findAll();

        if (warehouses.isEmpty()) {
            throw new NoWarehouseFoundException("No warehouses available in the system.");
        }

        Warehouse nearest = null;
        double minDistance = Double.MAX_VALUE;

        for (Warehouse warehouse : warehouses) {
            double distance = LocationUtils.calculateDistance(
                    seller.getLatitude(), seller.getLongitude(),
                    warehouse.getLatitude(), warehouse.getLongitude());

            if (distance < minDistance) {
                minDistance = distance;
                nearest = warehouse;
            }
        }

        return nearest;
    }
}
