package com.practice.access_tech_inventory.dto;

import com.practice.access_tech_inventory.enums.RestockPriority;
import com.practice.access_tech_inventory.enums.StockState;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponseDTO {

    private Long id;
    private String name;
    private BigDecimal price;
    private Integer quantity;
    private Long categoryId;
    private String categoryName;
    private StockState stockState;
    private String stockStateDisplayName;
    private RestockPriority restockPriority;
    private String restockPriorityDisplayName;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}