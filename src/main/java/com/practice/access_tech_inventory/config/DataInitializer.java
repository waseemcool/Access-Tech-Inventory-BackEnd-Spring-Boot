package com.practice.access_tech_inventory.config;

import com.practice.access_tech_inventory.entity.Category;
import com.practice.access_tech_inventory.entity.Product;
import com.practice.access_tech_inventory.enums.StockState;
import com.practice.access_tech_inventory.repository.CategoryRepo;
import com.practice.access_tech_inventory.repository.ProductRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final ProductRepo productRepository;
    private final CategoryRepo categoryRepository;

    @Override
    public void run(String... args) {
        if (categoryRepository.count() == 0) {
            // Create Categories first
            Category electronics = categoryRepository.save(new Category("Electronics", "Electronic devices and gadgets"));
            Category accessories = categoryRepository.save(new Category("Accessories", "Phone and computer accessories"));
            Category appliances = categoryRepository.save(new Category("Appliances", "Home and kitchen appliances"));

            System.out.println("Categories initialized: Electronics, Accessories, Appliances");

            // Create products
            List<Product> products = Arrays.asList(
                    createProduct("Sony Xperia XZ1", new BigDecimal("1000.00"), 45, electronics, StockState.IN_STOCK),
                    createProduct("Sony Xperia XA1", new BigDecimal("1100.00"), 32, electronics, StockState.IN_STOCK),
                    createProduct("Sony Xperia XA1 Ultra", new BigDecimal("2000.00"), 8, electronics, StockState.LOW_STOCK),
                    createProduct("HUAWEI Mate 50", new BigDecimal("1700.00"), 15, electronics, StockState.IN_STOCK),
                    createProduct("HUAWEI Pura 70 Ultra", new BigDecimal("3000.00"), 67, electronics, StockState.IN_STOCK),
                    createProduct("HUAWEI nova 13", new BigDecimal("3700.00"), 3, electronics, StockState.LOW_STOCK),
                    createProduct("Xiaomi 13", new BigDecimal("700.00"), 0, electronics, StockState.OUT_OF_STOCK),
                    createProduct("OPPO A3x", new BigDecimal("340.00"), 28, electronics, StockState.IN_STOCK),

                    createProduct("USB-C Charger 100W", new BigDecimal("40.00"), 120, accessories, StockState.IN_STOCK),
                    createProduct("AirPods Pro 2", new BigDecimal("240.00"), 55, accessories, StockState.IN_STOCK),
                    createProduct("MagSafe Wallet", new BigDecimal("50.00"), 4, accessories, StockState.LOW_STOCK),
                    createProduct("Sony Watch Band", new BigDecimal("40.00"), 89, accessories, StockState.IN_STOCK),
                    createProduct("Laptop Stand Aluminum", new BigDecimal("70.00"), 0, accessories, StockState.OUT_OF_STOCK),
                    createProduct("Wireless Mouse", new BigDecimal("20.00"), 156, accessories, StockState.IN_STOCK),
                    createProduct("Mechanical Keyboard", new BigDecimal("140.00"), 42, accessories, StockState.IN_STOCK),
                    createProduct("Monitor Arm", new BigDecimal("110.00"), 7, accessories, StockState.LOW_STOCK),
                    createProduct("HDMI Cable 4K", new BigDecimal("10.00"), 230, accessories, StockState.IN_STOCK),
                    createProduct("Phone Case Premium", new BigDecimal("30.00"), 0, accessories, StockState.DISCONTINUED),

                    createProduct("Dyson V15 Vacuum", new BigDecimal("740.00"), 12, appliances, StockState.IN_STOCK),
                    createProduct("KitchenAid Mixer", new BigDecimal("440.00"), 18, appliances, StockState.IN_STOCK),
                    createProduct("Instant Pot Pro", new BigDecimal("160.00"), 5, appliances, StockState.LOW_STOCK),
                    createProduct("Nespresso Machine", new BigDecimal("100.00"), 35, appliances, StockState.IN_STOCK),
                    createProduct("Air Fryer XL", new BigDecimal("120.00"), 2, appliances, StockState.LOW_STOCK),
                    createProduct("Robot Vacuum", new BigDecimal("500.00"), 0, appliances, StockState.OUT_OF_STOCK),
                    createProduct("Blender Pro", new BigDecimal("80.00"), 48, appliances, StockState.IN_STOCK),
                    createProduct("Toaster 4-Slice", new BigDecimal("70.00"), 62, appliances, StockState.IN_STOCK),
                    createProduct("Electric Kettle", new BigDecimal("40.00"), 95, appliances, StockState.IN_STOCK),
                    createProduct("Microwave Oven", new BigDecimal("140.00"), 0, appliances, StockState.DISCONTINUED)
            );

            productRepository.saveAll(products);
            System.out.println("Sample data initialized with " + products.size() + " products.");
        }
    }

    private Product createProduct(String name, BigDecimal price, int quantity, Category category, StockState state) {
        Product product = new Product();
        product.setName(name);
        product.setPrice(price);
        product.setQuantity(quantity);
        product.setCategory(category);
        product.setStockState(state);

        LocalDateTime now = LocalDateTime.now();
        product.setCreatedAt(now);
        product.setUpdatedAt(now);

        return product;
    }
}