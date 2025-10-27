package com.redis.cache.java.spring.example.service;

import com.redis.cache.java.spring.example.model.Product;
import com.redis.cache.java.spring.example.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@SpringBootTest
@EnableCaching
public class ProductServiceTest {

    @MockBean
    private ProductRepository productRepository;

    @Autowired
    private ProductService productService;

    @Autowired
    private CacheManager cacheManager;

    @BeforeEach
    void setUp() {
        // Ensure the cache is cleared before each test
        if (cacheManager.getCache("products") != null) {
            cacheManager.getCache("products").clear();
        }
    }

    @Test
    public void testGetProductById_Cacheable() {
        // Arrange
        Long productId = 1L;
        Product product = new Product();
        product.setId(productId);
        product.setName("Test Product");

        when(productRepository.findById(productId)).thenReturn(Optional.of(product));

        // Act - First call (should fetch from database)
        Optional<Product> firstCall = productService.getProductById(productId);

        // Act - Second call (should fetch from cache)
        Optional<Product> secondCall = productService.getProductById(productId);

        // Assert - compare contents rather than instance equality
        assertTrue(firstCall.isPresent(), "First call should return a product");
        assertTrue(secondCall.isPresent(), "Second call should return a product");
        assertEquals(firstCall.get().getId(), secondCall.get().getId(), "Product IDs should match");
        assertEquals(firstCall.get().getName(), secondCall.get().getName(), "Product names should match");

        // Verify repository was called only once
        verify(productRepository, times(1)).findById(productId);
    }
}
