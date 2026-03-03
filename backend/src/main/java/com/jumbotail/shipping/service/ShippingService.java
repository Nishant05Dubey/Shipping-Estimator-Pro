package com.jumbotail.shipping.service;

import com.jumbotail.shipping.dto.*;
import com.jumbotail.shipping.model.Customer;
import com.jumbotail.shipping.model.Product;
import com.jumbotail.shipping.model.Warehouse;
import com.jumbotail.shipping.repository.CustomerRepository;
import com.jumbotail.shipping.repository.ProductRepository;
import com.jumbotail.shipping.repository.WarehouseRepository;
import com.jumbotail.shipping.service.strategy.TransportModeStrategy;
import com.jumbotail.shipping.service.strategy.TransportStrategyFactory;
import com.jumbotail.shipping.util.LocationUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ShippingService {

        private final WarehouseService warehouseService;
        private final WarehouseRepository warehouseRepository;
        private final CustomerRepository customerRepository;
        private final ProductRepository productRepository;
        private final TransportStrategyFactory transportStrategyFactory;

        /**
         * Calculates shipping for a specific warehouse and customer (GET endpoint
         * logic)
         */
        public ShippingChargeOnlyResponse calculateShipping(Long warehouseId, Long customerId, Long productId,
                        String deliverySpeed) {
                Warehouse warehouse = warehouseRepository.findById(warehouseId)
                                .orElseThrow(() -> new IllegalArgumentException("Invalid Warehouse ID"));

                double totalCost = performCalculation(warehouse, customerId, productId, deliverySpeed);
                return ShippingChargeOnlyResponse.builder().shippingCharge(totalCost).build();
        }

        /**
         * Calculates shipping by automatically finding nearest warehouse (POST endpoint
         * logic)
         */
        public CalculatedShippingResponse calculateShippingAuto(ShippingChargeRequest request) {
                Warehouse nearestWarehouse = warehouseService.findNearestWarehouse(request.getSellerId());
                double totalCost = performCalculation(nearestWarehouse, request.getCustomerId(), request.getProductId(),
                                request.getDeliverySpeed());

                LocationDto loc = LocationDto.builder()
                                .lat(nearestWarehouse.getLatitude())
                                .lng(nearestWarehouse.getLongitude())
                                .build();

                NearestWarehouseResponse nearestWarehouseResponse = NearestWarehouseResponse.builder()
                                .warehouseId(nearestWarehouse.getId())
                                .warehouseLocation(loc)
                                .build();

                return CalculatedShippingResponse.builder()
                                .shippingCharge(totalCost)
                                .nearestWarehouse(nearestWarehouseResponse)
                                .build();
        }

        private double performCalculation(Warehouse warehouse, Long customerId, Long productId, String deliverySpeed) {
                Customer customer = customerRepository.findById(customerId)
                                .orElseThrow(() -> new IllegalArgumentException("Invalid Customer ID"));

                Product product = productRepository.findById(productId)
                                .orElseThrow(() -> new IllegalArgumentException("Invalid Product ID"));

                double distance = LocationUtils.calculateDistance(
                                warehouse.getLatitude(), warehouse.getLongitude(),
                                customer.getLatitude(), customer.getLongitude());

                TransportModeStrategy strategy = transportStrategyFactory.getStrategyForDistance(distance);
                double transportCost = strategy.calculateCost(distance, product.getWeightInKg());

                double baseCost = 10.0;
                double weightCost = 0.0;

                if ("EXPRESS".equalsIgnoreCase(deliverySpeed)) {
                        weightCost = 1.2 * product.getWeightInKg();
                }

                return baseCost + weightCost + transportCost;
        }
}
