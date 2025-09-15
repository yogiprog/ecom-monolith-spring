package com.example.ecommerce.service.interfaces;


import com.example.ecommerce.model.Order;
import com.example.ecommerce.model.enums.OrderStatus;

import java.util.List;
import java.util.Optional;

public interface OrderService {
    Order createOrder(Order order);
    Order updateOrder(Long id, Order order);
    void deleteOrder(Long id);
    Optional<Order> getOrderById(Long id);
    List<Order> getOrdersByUserId(Long userId);
    List<Order> getOrdersByStatus(OrderStatus status);
    List<Order> getAllOrders();
}

