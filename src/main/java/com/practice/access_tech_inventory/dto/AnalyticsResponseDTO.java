package com.practice.access_tech_inventory.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AnalyticsResponseDTO {

    private Long totalProducts;
    private Long lowStockProductsCount;
    private Long outOfStockProductsCount;
    private Double totalInventoryValue;
    private Map<String, Long> productsCountByCategory;
    private Map<String, Long> productsCountByStockState;
    private Map<String, Long> totalProductsQuantityByCategory;
    private List<ProductResponseDTO> criticalRestockProducts;

}