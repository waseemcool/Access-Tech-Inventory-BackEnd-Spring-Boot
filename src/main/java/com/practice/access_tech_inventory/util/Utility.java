package com.practice.access_tech_inventory.util;

import com.practice.access_tech_inventory.dto.ProductResponseDTO;
import com.practice.access_tech_inventory.entity.Product;
import com.practice.access_tech_inventory.enums.RestockPriority;
import com.practice.access_tech_inventory.enums.StockState;

public class Utility {

    private static final int CRITICAL_THRESHOLD = 5;
    private static final int HIGH_THRESHOLD = 10;
    private static final int MEDIUM_THRESHOLD = 25;
    private static final int LOW_THRESHOLD = 50;

    public static RestockPriority calculateRestockPriority(StockState currentState, int quantity) {
        if(currentState == StockState.DISCONTINUED){
            return RestockPriority.NONE;
        }

        if(quantity <= CRITICAL_THRESHOLD){
            return RestockPriority.CRITICAL;
        }else if(quantity <= HIGH_THRESHOLD){
            return RestockPriority.HIGH;
        }else if(quantity <= MEDIUM_THRESHOLD){
            return RestockPriority.MEDIUM;
        }else if(quantity <= LOW_THRESHOLD){
            return RestockPriority.LOW;
        }else {
            return RestockPriority.NONE;
        }
    }

    public static ProductResponseDTO convertToDTO(Product product){
        RestockPriority priority = Utility.calculateRestockPriority(product.getStockState(), product.getQuantity());
        return new ProductResponseDTO(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getQuantity(),
                product.getCategory().getId(),
                product.getCategory().getName(),
                product.getStockState(),
                product.getStockState().getDisplayName(),
                priority,
                priority.getDisplayName(),
                product.getCreatedAt(),
                product.getUpdatedAt()
        );
    }

    public static StockState determineStockState(int quantity){
        if(quantity == 0){
            return StockState.OUT_OF_STOCK;
        }else if(quantity <= HIGH_THRESHOLD){
            return StockState.LOW_STOCK;
        }else {
            return StockState.IN_STOCK;
        }
    }

}