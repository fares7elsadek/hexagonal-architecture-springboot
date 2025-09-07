package com.example.hexagonal.application.port.out;

import com.example.hexagonal.domain.model.Product;

public interface NotificationPort {
    void notifyLowStock(Product product);
    void notifyProductCreated(Product product);
}
