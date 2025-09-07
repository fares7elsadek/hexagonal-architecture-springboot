package com.example.hexagonal.infrastructure.adapter.out.notification;

import com.example.hexagonal.application.port.out.NotificationPort;
import com.example.hexagonal.domain.model.Product;

public class EmailNotificationAdapter implements NotificationPort {
    @Override
    public void notifyLowStock(Product product) {

    }

    @Override
    public void notifyProductCreated(Product product) {

    }
}
