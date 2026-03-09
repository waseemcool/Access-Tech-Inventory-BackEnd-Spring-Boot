package com.practice.access_tech_inventory.service;

import com.practice.access_tech_inventory.dto.ApiResponseDTO;
import com.practice.access_tech_inventory.dto.ProductRequestDTO;
import com.practice.access_tech_inventory.dto.ProductResponseDTO;
import com.practice.access_tech_inventory.entity.Category;
import com.practice.access_tech_inventory.entity.Product;
import com.practice.access_tech_inventory.enums.StockState;
import com.practice.access_tech_inventory.repository.CategoryRepo;
import com.practice.access_tech_inventory.repository.ProductRepo;
import com.practice.access_tech_inventory.util.Utility;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final ProductRepo productRepo;
    private final CategoryRepo categoryRepo;

    public ProductService(ProductRepo productRepo, CategoryRepo categoryRepo) {
        this.productRepo = productRepo;
        this.categoryRepo = categoryRepo;
    }

    public List<ProductResponseDTO> getAllProducts() {
        return productRepo.findAll().stream()
                .map(p -> Utility.convertToDTO(p))
                .sorted(Comparator.comparing(p -> p.getRestockPriority().getLevel()))
                .collect(Collectors.toList());
    }

    public ProductResponseDTO getProductById(Long id) {
        Product product = productRepo.findById(id).orElseThrow(() -> new RuntimeException("Product not found with Id " + id));
        return Utility.convertToDTO(product);
    }

    public List<ProductResponseDTO> getProductsByCategory(Long id) {
        return productRepo.findAllByCategoryId(id).stream()
                .map(Utility::convertToDTO)
                .sorted(Comparator.comparing(p -> p.getRestockPriority().getLevel()))
                .collect(Collectors.toList());
    }

    public List<ProductResponseDTO> getProductsByStockState(StockState state) {
        return productRepo.findAllByStockState(state).stream()
                .map(Utility::convertToDTO)
                .sorted(Comparator.comparing(p -> p.getRestockPriority().getLevel()))
                .collect(Collectors.toList());
    }

    @Transactional
    public ApiResponseDTO<ProductResponseDTO> saveProduct(ProductRequestDTO request){
        Optional<Product> existProduct = productRepo.findByName(request.getName());

        if(existProduct.isPresent()){
            ProductResponseDTO existProductResponse = Utility.convertToDTO(existProduct.get());

            return ApiResponseDTO.error(
                    "Product already exists with this Name",
                    existProductResponse,
                    "DUPLICATE_PRODUCT"
            );
        }

        Category category = categoryRepo.findById(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found with Id " + request.getCategoryId()));

        Product product = new Product();
        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setQuantity(request.getQuantity());
        product.setCategory(category);

        StockState state = request.getStockState() != null
                ? request.getStockState()
                : Utility.determineStockState(request.getQuantity());
        product.setStockState(state);

        LocalDateTime now = LocalDateTime.now();
        product.setCreatedAt(now);
        product.setUpdatedAt(now);

        Product savedProduct = productRepo.save(product);
        ProductResponseDTO productResponseDTO = Utility.convertToDTO(savedProduct);

        return ApiResponseDTO.success("Product Saved Successfully", productResponseDTO);
    }

    @Transactional
    public ApiResponseDTO<ProductResponseDTO> updateProduct(Long id, ProductRequestDTO request){
        Product product = productRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with Id " + id));

        Category category = categoryRepo.findById(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found with Id " + request.getCategoryId()));

        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setQuantity(request.getQuantity());
        product.setCategory(category);

        StockState state = request.getStockState() != null
                ? request.getStockState()
                : Utility.determineStockState(request.getQuantity());
        product.setStockState(state);

        product.setUpdatedAt(LocalDateTime.now());

        Product updatedProduct = productRepo.save(product);
        ProductResponseDTO productResponseDTO = Utility.convertToDTO(updatedProduct);

        return ApiResponseDTO.success("Product Updated Successfully", productResponseDTO);
    }

    @Transactional
    public void removeProduct(Long id){
        if (productRepo.existsById(id)){
            productRepo.deleteById(id);
        }
    }

}