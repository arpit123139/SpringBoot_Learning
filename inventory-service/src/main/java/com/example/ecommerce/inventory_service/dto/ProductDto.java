package com.example.ecommerce.inventory_service.dto;

import lombok.Data;

@Data
public class ProductDto {

    private Long id;

    private String title;

    private Integer stock;

    private Double price;
}
