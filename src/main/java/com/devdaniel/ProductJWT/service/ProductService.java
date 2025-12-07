package com.devdaniel.ProductJWT.service;

import com.devdaniel.ProductJWT.domain.product.Product;
import com.devdaniel.ProductJWT.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public void save(Product product) {
        productRepository.save(product);
    }

    public Product findById(String id) {
        return productRepository.findById(UUID.fromString(id)).orElse(null);
    }

    public List<Product> findAll() {
        return productRepository.findAll();
    }
}
