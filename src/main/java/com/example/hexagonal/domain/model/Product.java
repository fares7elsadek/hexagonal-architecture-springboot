package com.example.hexagonal.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Product {
    private Long id;
    private String name;
    private String description;
    private Double price;
    private Integer quantity;

    public boolean isAvailable(){
        return quantity > 0;
    }

    public void reduceQuantity(int amount){
        if(quantity < amount){
            throw new IllegalArgumentException("Insufficient quantity");
        }
        this.quantity -= amount;
    }
}
