package com.ecommerce.paymod.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ecommerce.paymod.entity.Order;
import com.ecommerce.paymod.enums.OrderStatus;
import com.ecommerce.paymod.repository.OrderRepository;
import com.ecommerce.paymod.service.OrderService;

@Service
@Transactional
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;

    public OrderServiceImpl(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public Order placeOrder(Long userId, List<Long> productIds) {
        throw new UnsupportedOperationException(
                "Checkout implementation pending"
        );
    }

    @Override
    @Transactional(readOnly = true)
    public Order getOrderById(Long orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() ->
                        new RuntimeException("Order not found"));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Order> getOrdersByUser(Long userId) {
        return orderRepository.findByUserId(userId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    @Override
    public Order updateOrderStatus(Long orderId, OrderStatus status) {

        Order order = getOrderById(orderId);
        order.setStatus(status);

        return orderRepository.save(order);
    }

    @Override
    public void cancelOrder(Long orderId) {

        Order order = getOrderById(orderId);

        if (order.getStatus() == OrderStatus.CANCELLED) {
            throw new IllegalStateException("Order already cancelled");
        }

        if (order.getStatus() == OrderStatus.SHIPPED ||
                order.getStatus() == OrderStatus.DELIVERED) {
            throw new IllegalStateException(
                    "Cannot cancel shipped or delivered order");
        }

        order.setStatus(OrderStatus.CANCELLED);

        orderRepository.save(order);
    }
}