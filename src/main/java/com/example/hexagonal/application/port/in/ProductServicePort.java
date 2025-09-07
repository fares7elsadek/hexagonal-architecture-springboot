package com.example.hexagonal.application.port.in;

import com.example.hexagonal.domain.model.Product;

import java.util.List;

public interface ProductServicePort {
    Product createProduct(CreateProductCommand command);
    Product getProductById(Long id);
    List<Product> getAllProducts();
    Product updateProduct(Long id, UpdateProductCommand command);
    void deleteProduct(Long id);
    List<Product> searchProducts(String name);
    Product purchaseProduct(Long id, Integer quantity);
}
