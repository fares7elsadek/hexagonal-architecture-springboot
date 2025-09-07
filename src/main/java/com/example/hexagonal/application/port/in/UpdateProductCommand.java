package com.example.hexagonal.application.port.in;

public record UpdateProductCommand(String name,
                                   String description,
                                   Double price,
                                   Integer quantity) {
}
