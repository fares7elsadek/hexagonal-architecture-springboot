package com.example.hexagonal.infrastructure.adapter.out.persistence.repository;

import com.example.hexagonal.infrastructure.adapter.out.persistence.entity.ProductJpaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductJpaRepository extends JpaRepository<ProductJpaEntity,Long> {
    List<ProductJpaEntity> findByNameContainingIgnoreCase(String name);
}
