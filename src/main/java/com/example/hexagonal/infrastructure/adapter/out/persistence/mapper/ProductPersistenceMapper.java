package com.example.hexagonal.infrastructure.adapter.out.persistence.mapper;

import com.example.hexagonal.domain.model.Product;
import com.example.hexagonal.infrastructure.adapter.out.persistence.entity.ProductJpaEntity;

public class ProductPersistenceMapper {
    public ProductJpaEntity toJpaEntity(Product product) {
        ProductJpaEntity entity = new ProductJpaEntity();
        entity.setId(product.getId());
        entity.setName(product.getName());
        entity.setDescription(product.getDescription());
        entity.setPrice(product.getPrice());
        entity.setQuantity(product.getQuantity());
        return entity;
    }

    public Product toDomain(ProductJpaEntity entity) {
        Product product = new Product();
        product.setId(entity.getId());
        product.setName(entity.getName());
        product.setDescription(entity.getDescription());
        product.setPrice(entity.getPrice());
        product.setQuantity(entity.getQuantity());
        return product;
    }
}
