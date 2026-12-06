
package com.ecommerce.Ecommerce.order.service;

import com.ecommerce.Ecommerce.order.entity.Order;
import com.ecommerce.Ecommerce.order.entity.OrderItem;
import com.ecommerce.Ecommerce.order.repository.OrderRepository;
import com.ecommerce.Ecommerce.order.repository.OrderItemRepository;

import com.ecommerce.Ecommerce.customer.entity.User;
import com.ecommerce.Ecommerce.customer.repository.UserRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final UserRepository userRepository;

    // Get customer's order history
    public List<Order> getCustomerOrders() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("Customer not found"));

        return orderRepository.findByUserIdOrderByOrderDateDesc(
                user.getId());
    }

    // Get items belonging to a particular order
    public List<OrderItem> getOrderItems(Long orderId) {

        List<Order> orders = getCustomerOrders();

        boolean orderBelongsToCustomer = orders.stream()
                .anyMatch(order -> order.getOrderId().equals(orderId));

        if (!orderBelongsToCustomer) {
            throw new RuntimeException("Order not found");
        }

        return orderItemRepository.findByOrderId(orderId);
    }
}
