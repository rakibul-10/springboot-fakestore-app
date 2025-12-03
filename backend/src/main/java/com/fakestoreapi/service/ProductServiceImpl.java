package com.fakestoreapi.service;

import com.fakestoreapi.dto.ProductDTO;
import com.fakestoreapi.dto.CreateProductDTO;
import com.fakestoreapi.dto.UpdateProductDTO;
import com.fakestoreapi.dto.PaginatedResponse;
import com.fakestoreapi.exception.ApiException;
import com.fakestoreapi.exception.ResourceNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.client.RestClientException;

import java.util.*;
import java.util.stream.Collectors;

@Service
@Slf4j
public class ProductServiceImpl implements ProductService {

    @Autowired
    private RestTemplate restTemplate;

    @Value("${fakestoreapi.base-url}")
    private String fakeStoreApiUrl;

    private static final String PRODUCTS_ENDPOINT = "/products";

    @Override
    public List<ProductDTO> getAllProducts() {
        try {
            String url = fakeStoreApiUrl + PRODUCTS_ENDPOINT;
            ProductDTO[] products = restTemplate.getForObject(url, ProductDTO[].class);
            return products != null ? Arrays.asList(products) : new ArrayList<>();
        } catch (RestClientException e) {
            log.error("Error fetching products from FakeStore API", e);
            throw new ApiException("Failed to fetch products: " + e.getMessage());
        }
    }

    @Override
    public PaginatedResponse<ProductDTO> getProductsPaginated(int page, int size, String search) {
        try {
            List<ProductDTO> allProducts = getAllProducts();

            // Filter by search term
            if (search != null && !search.isEmpty()) {
                String searchLower = search.toLowerCase();
                allProducts = allProducts.stream()
                        .filter(p -> p.getTitle().toLowerCase().contains(searchLower) ||
                                p.getDescription().toLowerCase().contains(searchLower))
                        .collect(Collectors.toList());
            }

            long total = allProducts.size();
            int totalPages = (int) Math.ceil((double) total / size);
            int start = page * size;
            int end = Math.min(start + size, (int) total);

            List<ProductDTO> pageContent = allProducts.subList(start, end);

            return PaginatedResponse.<ProductDTO>builder()
                    .content(pageContent)
                    .page(page)
                    .pageSize(size)
                    .totalElements(total)
                    .totalPages(totalPages)
                    .hasNext(page < totalPages - 1)
                    .hasPrevious(page > 0)
                    .build();
        } catch (Exception e) {
            log.error("Error fetching paginated products", e);
            throw new ApiException("Failed to fetch paginated products: " + e.getMessage());
        }
    }

    @Override
    public ProductDTO getProductById(Long id) {
        try {
            String url = fakeStoreApiUrl + PRODUCTS_ENDPOINT + "/" + id;
            ProductDTO product = restTemplate.getForObject(url, ProductDTO.class);
            if (product == null) {
                throw new ResourceNotFoundException("Product not found with id: " + id);
            }
            return product;
        } catch (RestClientException e) {
            log.error("Error fetching product by id: {}", id, e);
            throw new ResourceNotFoundException("Product not found with id: " + id);
        }
    }

    @Override
    public List<ProductDTO> getProductsByCategory(String category) {
        try {
            String url = fakeStoreApiUrl + PRODUCTS_ENDPOINT + "/category/" + category;
            ProductDTO[] products = restTemplate.getForObject(url, ProductDTO[].class);
            return products != null ? Arrays.asList(products) : new ArrayList<>();
        } catch (RestClientException e) {
            log.error("Error fetching products by category: {}", category, e);
            throw new ApiException("Failed to fetch products by category: " + e.getMessage());
        }
    }

    @Override
    public ProductDTO createProduct(CreateProductDTO productDTO) {
        try {
            String url = fakeStoreApiUrl + PRODUCTS_ENDPOINT;
            ProductDTO response = restTemplate.postForObject(url, productDTO, ProductDTO.class);
            if (response == null) {
                throw new ApiException("Failed to create product");
            }
            return response;
        } catch (RestClientException e) {
            log.error("Error creating product", e);
            throw new ApiException("Failed to create product: " + e.getMessage());
        }
    }

    @Override
    public ProductDTO updateProduct(Long id, UpdateProductDTO productDTO) {
        try {
            String url = fakeStoreApiUrl + PRODUCTS_ENDPOINT + "/" + id;
            restTemplate.put(url, productDTO);
            return getProductById(id);
        } catch (RestClientException e) {
            log.error("Error updating product with id: {}", id, e);
            throw new ApiException("Failed to update product: " + e.getMessage());
        }
    }

    @Override
    public void deleteProduct(Long id) {
        try {
            String url = fakeStoreApiUrl + PRODUCTS_ENDPOINT + "/" + id;
            restTemplate.delete(url);
            log.info("Product deleted with id: {}", id);
        } catch (RestClientException e) {
            log.error("Error deleting product with id: {}", id, e);
            throw new ApiException("Failed to delete product: " + e.getMessage());
        }
    }

    @Override
    public List<String> getAllCategories() {
        try {
            String url = fakeStoreApiUrl + "/products/categories";
            String[] categories = restTemplate.getForObject(url, String[].class);
            return categories != null ? Arrays.asList(categories) : new ArrayList<>();
        } catch (RestClientException e) {
            log.error("Error fetching categories", e);
            throw new ApiException("Failed to fetch categories: " + e.getMessage());
        }
    }

}
