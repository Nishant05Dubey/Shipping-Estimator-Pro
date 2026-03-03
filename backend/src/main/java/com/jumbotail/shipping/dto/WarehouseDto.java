package com.jumbotail.shipping.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class WarehouseDto {
    private Long id;
    private String name;
    private double latitude;
    private double longitude;
}
