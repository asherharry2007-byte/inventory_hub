package com.ecommerce.paymod.service;

import java.util.List;

import com.ecommerce.paymod.entity.Order;
import com.ecommerce.paymod.enums.OrderStatus;

public interface OrderService {

    Order placeOrder(Long userId, List<Long> productIds);

    Order getOrderById(Long orderId);

    List<Order> getOrdersByUser(Long userId);

    List<Order> getAllOrders();

    Order updateOrderStatus(Long orderId, OrderStatus status);

    void cancelOrder(Long orderId);

}