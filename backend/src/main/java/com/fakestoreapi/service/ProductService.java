package com.fakestoreapi.service;

import com.fakestoreapi.dto.ProductDTO;
import com.fakestoreapi.dto.CreateProductDTO;
import com.fakestoreapi.dto.UpdateProductDTO;
import com.fakestoreapi.dto.PaginatedResponse;
import java.util.List;

public interface ProductService {
    List<ProductDTO> getAllProducts();
    PaginatedResponse<ProductDTO> getProductsPaginated(int page, int size, String search);
    ProductDTO getProductById(Long id);
    List<ProductDTO> getProductsByCategory(String category);
    ProductDTO createProduct(CreateProductDTO productDTO);
    ProductDTO updateProduct(Long id, UpdateProductDTO productDTO);
    void deleteProduct(Long id);
    List<String> getAllCategories();
}
