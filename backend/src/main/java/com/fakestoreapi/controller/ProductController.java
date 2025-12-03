package com.fakestoreapi.controller;

import com.fakestoreapi.dto.ProductDTO;
import com.fakestoreapi.dto.CreateProductDTO;
import com.fakestoreapi.dto.UpdateProductDTO;
import com.fakestoreapi.dto.PaginatedResponse;
import com.fakestoreapi.dto.ApiResponse;
import com.fakestoreapi.service.ProductService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:5500", "http://127.0.0.1:5500", "*"})
@Slf4j
public class ProductController {

    @Autowired
    private ProductService productService;

    private String getCurrentTimestamp() {
        return LocalDateTime.now().format(DateTimeFormatter.ISO_DATE_TIME);
    }

    @GetMapping
    public ResponseEntity<?> getAllProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search) {

        log.info("Fetching products - page: {}, size: {}, search: {}", page, size, search);

        PaginatedResponse<ProductDTO> response = productService.getProductsPaginated(page, size, search);

        ApiResponse<?> apiResponse = ApiResponse.builder()
                .success(true)
                .message("Products fetched successfully")
                .data(response)
                .timestamp(getCurrentTimestamp())
                .build();

        return ResponseEntity.ok(apiResponse);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getProductById(@PathVariable Long id) {
        log.info("Fetching product with id: {}", id);

        ProductDTO product = productService.getProductById(id);

        ApiResponse<?> apiResponse = ApiResponse.builder()
                .success(true)
                .message("Product fetched successfully")
                .data(product)
                .timestamp(getCurrentTimestamp())
                .build();

        return ResponseEntity.ok(apiResponse);
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<?> getProductsByCategory(@PathVariable String category) {
        log.info("Fetching products by category: {}", category);

        List<ProductDTO> products = productService.getProductsByCategory(category);

        ApiResponse<?> apiResponse = ApiResponse.builder()
                .success(true)
                .message("Products fetched successfully")
                .data(products)
                .timestamp(getCurrentTimestamp())
                .build();

        return ResponseEntity.ok(apiResponse);
    }

    @PostMapping
    public ResponseEntity<?> createProduct(@RequestBody CreateProductDTO productDTO) {
        log.info("Creating new product: {}", productDTO.getTitle());

        ProductDTO createdProduct = productService.createProduct(productDTO);

        ApiResponse<?> apiResponse = ApiResponse.builder()
                .success(true)
                .message("Product created successfully")
                .data(createdProduct)
                .timestamp(getCurrentTimestamp())
                .build();

        return ResponseEntity.status(HttpStatus.CREATED).body(apiResponse);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateProduct(
            @PathVariable Long id,
            @RequestBody UpdateProductDTO productDTO) {

        log.info("Updating product with id: {}", id);

        ProductDTO updatedProduct = productService.updateProduct(id, productDTO);

        ApiResponse<?> apiResponse = ApiResponse.builder()
                .success(true)
                .message("Product updated successfully")
                .data(updatedProduct)
                .timestamp(getCurrentTimestamp())
                .build();

        return ResponseEntity.ok(apiResponse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable Long id) {
        log.info("Deleting product with id: {}", id);

        productService.deleteProduct(id);

        ApiResponse<?> apiResponse = ApiResponse.builder()
                .success(true)
                .message("Product deleted successfully")
                .data(null)
                .timestamp(getCurrentTimestamp())
                .build();

        return ResponseEntity.ok(apiResponse);
    }

    @GetMapping("/categories/all")
    public ResponseEntity<?> getAllCategories() {
        log.info("Fetching all categories");

        List<String> categories = productService.getAllCategories();

        ApiResponse<?> apiResponse = ApiResponse.builder()
                .success(true)
                .message("Categories fetched successfully")
                .data(categories)
                .timestamp(getCurrentTimestamp())
                .build();

        return ResponseEntity.ok(apiResponse);
    }
}
