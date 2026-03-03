package com.jumbotail.shipping.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private double sellingPrice;

    private double weightInKg;

    // Dimensions can be stored as a unified string or individually; we'll store
    // them as standard strings or JSON if needed.
    // Simplifying to volume in cubic meters or just dimension string since cost is
    // purely weight based.
    private String dimensions;

}
