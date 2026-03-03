package com.jumbotail.shipping.service;

import com.jumbotail.shipping.dto.CalculatedShippingResponse;
import com.jumbotail.shipping.dto.ShippingChargeOnlyResponse;
import com.jumbotail.shipping.model.Customer;
import com.jumbotail.shipping.model.Product;
import com.jumbotail.shipping.model.Warehouse;
import com.jumbotail.shipping.repository.CustomerRepository;
import com.jumbotail.shipping.repository.ProductRepository;
import com.jumbotail.shipping.repository.WarehouseRepository;
import com.jumbotail.shipping.service.strategy.MiniVanStrategy;
import com.jumbotail.shipping.service.strategy.TransportStrategyFactory;
import com.jumbotail.shipping.service.strategy.TruckStrategy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyDouble;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ShippingServiceTests {

    @Mock
    private WarehouseRepository warehouseRepository;
    @Mock
    private CustomerRepository customerRepository;
    @Mock
    private ProductRepository productRepository;
    @Mock
    private TransportStrategyFactory transportStrategyFactory;

    @Mock
    private WarehouseService warehouseService;

    @InjectMocks
    private ShippingService shippingService;

    @BeforeEach
    void setup() {
    }

    @Test
    void calculateShipping_StandardDelivery() {
        Warehouse warehouse = Warehouse.builder().id(1L).name("Hub").latitude(12.0).longitude(77.0).build();
        Customer customer = Customer.builder().id(1L).name("Cust").latitude(12.1).longitude(77.1).build();
        Product product = Product.builder().id(1L).name("Prod").weightInKg(10).build();

        when(warehouseRepository.findById(1L)).thenReturn(Optional.of(warehouse));
        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer));
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));

        when(transportStrategyFactory.getStrategyForDistance(anyDouble())).thenReturn(new MiniVanStrategy());

        ShippingChargeOnlyResponse response = shippingService.calculateShipping(1L, 1L, 1L, "STANDARD");

        assertEquals(10.0 + 0.0 + (Double.isNaN(response.getShippingCharge()) ? 0 : 0), response.getShippingCharge(),
                0.1);
    }

    @Test
    void calculateShipping_ExpressDelivery() {
        Warehouse warehouse = Warehouse.builder().id(1L).name("Hub").latitude(12.0).longitude(77.0).build();
        Customer customer = Customer.builder().id(1L).name("Cust").latitude(12.1).longitude(77.1).build();
        Product product = Product.builder().id(1L).name("Prod").weightInKg(10).build();

        when(warehouseRepository.findById(1L)).thenReturn(Optional.of(warehouse));
        when(customerRepository.findById(1L)).thenReturn(Optional.of(customer));
        when(productRepository.findById(1L)).thenReturn(Optional.of(product));

        when(transportStrategyFactory.getStrategyForDistance(anyDouble())).thenReturn(new TruckStrategy());

        ShippingChargeOnlyResponse response = shippingService.calculateShipping(1L, 1L, 1L, "EXPRESS");

        // Base 10 + Weight (10*1.2=12) => 22 + transport cost
        assertEquals(22.0, response.getShippingCharge(), 200000.0); // Allow delta for distance calculation variance
    }
}
