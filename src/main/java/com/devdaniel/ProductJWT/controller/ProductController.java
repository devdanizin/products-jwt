package com.devdaniel.ProductJWT.controller;

import com.devdaniel.ProductJWT.domain.product.Product;
import com.devdaniel.ProductJWT.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public ResponseEntity<Object> save(@RequestBody @Valid Product product) {
        productService.save(product);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> get(@PathVariable String id) {
        Product product = productService.findById(id);
        return ResponseEntity.ok(product);
    }

    @GetMapping
    public ResponseEntity<Object> getAll() {
        return ResponseEntity.ok(productService.findAll());
    }

}