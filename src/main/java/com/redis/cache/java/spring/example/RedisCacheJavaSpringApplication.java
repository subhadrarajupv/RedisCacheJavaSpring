package com.redis.cache.java.spring.example;

import com.redis.cache.java.spring.example.model.Product;
import com.redis.cache.java.spring.example.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@EnableCaching
@SpringBootApplication
public class RedisCacheJavaSpringApplication implements CommandLineRunner {

    @Autowired
    private ProductRepository productRepository;

    public static void main(String[] args) {
        SpringApplication.run(RedisCacheJavaSpringApplication.class, args);
    }

    @Override
    public void run(String... args) {
        // Preload database with sample data
        for (int i = 1; i <= 1000; i++) {
            Product product = new Product();
            product.setName("Product " + i);
            product.setDescription("Description for Product " + i);
            product.setPrice(i * 10.0);
            productRepository.save(product);
        }
    }
}
