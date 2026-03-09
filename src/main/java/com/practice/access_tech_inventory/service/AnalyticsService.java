package com.practice.access_tech_inventory.service;

import com.practice.access_tech_inventory.dto.AnalyticsResponseDTO;
import com.practice.access_tech_inventory.dto.ProductResponseDTO;
import com.practice.access_tech_inventory.enums.RestockPriority;
import com.practice.access_tech_inventory.repository.ProductRepo;
import com.practice.access_tech_inventory.util.Utility;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class AnalyticsService {

    private final ProductRepo productRepo;

    public AnalyticsService(ProductRepo productRepo) {
        this.productRepo = productRepo;
    }

    public AnalyticsResponseDTO getAnalytics(){
        AnalyticsResponseDTO analytics = new AnalyticsResponseDTO();

        analytics.setTotalProducts(productRepo.count());
        analytics.setLowStockProductsCount(productRepo.getLowStockProductsCount());
        analytics.setOutOfStockProductsCount(productRepo.getOutOfStockProductsCount());

        Double inventoryValue = productRepo.getTotalInventoryValue();
        analytics.setTotalInventoryValue(inventoryValue != null ? inventoryValue : 0.0);

        Map<String, Long> productsCountByCategory = new HashMap<>();
        for (Object[] result : productRepo.getProductsCountByCategory()){
            String category = (String) result[0];
            Long count = (Long) result[1];
            productsCountByCategory.put(category, count);
        }
        analytics.setProductsCountByCategory(productsCountByCategory);

        Map<String, Long> productsCountByStockState = new HashMap<>();
        for (Object[] result : productRepo.getProductsCountByStockState()){
            String stockState = result[0].toString();
            Long count = (Long) result[1];
            productsCountByStockState.put(stockState, count);
        }
        analytics.setProductsCountByStockState(productsCountByStockState);

        Map<String, Long> totalProductsQuantityByCategory = new HashMap<>();
        for(Object[] result : productRepo.getTotalProductsQuantityByCategory()){
            String category = (String) result[0];
            Long totalQuantity = (Long) result[1];
            totalProductsQuantityByCategory.put(category, totalQuantity);
        }
        analytics.setTotalProductsQuantityByCategory(totalProductsQuantityByCategory);

        List<ProductResponseDTO> criticalRestockProducts = productRepo.findAll().stream()
                .map(Utility::convertToDTO)
                .filter(p -> p.getRestockPriority() == RestockPriority.CRITICAL ||
                        p.getRestockPriority() == RestockPriority.HIGH)
                .sorted(Comparator.comparing(p -> p.getRestockPriority().getLevel()))
                .limit(10)
                .collect(Collectors.toList());
        analytics.setCriticalRestockProducts(criticalRestockProducts);

        return analytics;
    }
}