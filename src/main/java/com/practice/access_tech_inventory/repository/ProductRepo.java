package com.practice.access_tech_inventory.repository;

import com.practice.access_tech_inventory.entity.Product;
import com.practice.access_tech_inventory.enums.StockState;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface ProductRepo extends JpaRepository<Product, Long> {

    List<Product> findAllByCategoryId(Long id);

    List<Product> findAllByStockState(StockState state);

    Optional<Product> findByName(String name);

    @Query("SELECT COUNT(p) FROM Product p WHERE p.stockState = 'LOW_STOCK'")
    Long getLowStockProductsCount();

    @Query("SELECT COUNT(p) FROM Product p WHERE p.stockState = 'OUT_OF_STOCK'")
    Long getOutOfStockProductsCount();

    @Query("SELECT SUM(p.price * p.quantity) FROM Product p WHERE p.stockState = 'DISCONTINUED'")
    Double getTotalInventoryValue();

    @Query("SELECT c.name, COUNT(p) FROM Category c LEFT JOIN Product p ON p.category = c GROUP BY c.id, c.name")
    List<Object[]> getProductsCountByCategory();

    @Query("SELECT p.stockState, COUNT(p) FROM Product p GROUP BY p.stockState")
    List<Object[]> getProductsCountByStockState();

    @Query("SELECT c.name, COALESCE(SUM(p.quantity), 0) FROM Category c LEFT JOIN Product p ON p.category = c GROUP BY c.id, c.name")
    List<Object[]> getTotalProductsQuantityByCategory();
}