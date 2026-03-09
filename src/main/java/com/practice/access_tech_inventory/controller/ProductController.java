package com.practice.access_tech_inventory.controller;

import com.practice.access_tech_inventory.dto.ApiResponseDTO;
import com.practice.access_tech_inventory.dto.ProductRequestDTO;
import com.practice.access_tech_inventory.dto.ProductResponseDTO;
import com.practice.access_tech_inventory.enums.StockState;
import com.practice.access_tech_inventory.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public ResponseEntity<List<ProductResponseDTO>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> getProductById(@PathVariable Long id) {
        return ResponseEntity.ok(productService.getProductById(id));
    }

    @GetMapping("/category/{id}")
    public ResponseEntity<List<ProductResponseDTO>> getProductsByCategory(@PathVariable Long id) {
        return ResponseEntity.ok(productService.getProductsByCategory(id));
    }

    @GetMapping("/stock-state/{state}")
    public ResponseEntity<List<ProductResponseDTO>> getProductsByStockState(@PathVariable StockState state) {
        return ResponseEntity.ok(productService.getProductsByStockState(state));
    }

    @PostMapping
    public ResponseEntity<ApiResponseDTO<ProductResponseDTO>> saveProduct(@Valid @RequestBody ProductRequestDTO request){
        return ResponseEntity.ok(productService.saveProduct(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponseDTO<ProductResponseDTO>> updateProduct(@PathVariable Long id, @Valid @RequestBody ProductRequestDTO request){
        return ResponseEntity.ok(productService.updateProduct(id, request));
    }

    @DeleteMapping("/{id}")
    public String removeProduct(@PathVariable Long id){
        productService.removeProduct(id);
        return "Product Removed Successfully";
    }
}