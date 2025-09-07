package com.example.hexagonal.application.port.in;

public record CreateProductCommand(String name,
        String description,
        Double price,
        Integer quantity) {
}
