package com.example.hexagonal.infrastructure.adapter.out.persistence;

import com.example.hexagonal.application.port.out.ProductRepositoryPort;
import com.example.hexagonal.domain.model.Product;

import java.util.List;
import java.util.Optional;

public class ProductPersistenceAdapter implements ProductRepositoryPort {
    @Override
    public Product save(Product product) {
        return null;
    }

    @Override
    public Optional<Product> findById(Long id) {
        return Optional.empty();
    }

    @Override
    public List<Product> findAll() {
        return List.of();
    }

    @Override
    public void deleteById(Long id) {

    }

    @Override
    public List<Product> findByNameContaining(String name) {
        return List.of();
    }
}
