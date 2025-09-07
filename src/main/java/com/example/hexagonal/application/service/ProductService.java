package com.example.hexagonal.application.service;

import com.example.hexagonal.application.port.in.CreateProductCommand;
import com.example.hexagonal.application.port.in.ProductServicePort;
import com.example.hexagonal.application.port.in.UpdateProductCommand;
import com.example.hexagonal.domain.model.Product;

import java.util.List;

public class ProductService implements ProductServicePort {
    @Override
    public Product createProduct(CreateProductCommand command) {
        return null;
    }

    @Override
    public Product getProductById(Long id) {
        return null;
    }

    @Override
    public List<Product> getAllProducts() {
        return List.of();
    }

    @Override
    public Product updateProduct(Long id, UpdateProductCommand command) {
        return null;
    }

    @Override
    public void deleteProduct(Long id) {

    }

    @Override
    public List<Product> searchProducts(String name) {
        return List.of();
    }

    @Override
    public Product purchaseProduct(Long id, Integer quantity) {
        return null;
    }
}
