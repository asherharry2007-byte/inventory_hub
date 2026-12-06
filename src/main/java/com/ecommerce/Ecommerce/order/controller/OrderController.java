
package com.ecommerce.Ecommerce.order.controller;

import com.ecommerce.Ecommerce.order.entity.Order;
import com.ecommerce.Ecommerce.order.entity.OrderItem;
import com.ecommerce.Ecommerce.order.service.OrderService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customer/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    // View customer's order history
    @GetMapping
    public ResponseEntity<List<Order>> getCustomerOrders() {

        return ResponseEntity.ok(
                orderService.getCustomerOrders());
    }

    // View items in a particular order
    @GetMapping("/{orderId}/items")
    public ResponseEntity<List<OrderItem>> getOrderItems(
            @PathVariable Long orderId) {

        return ResponseEntity.ok(
                orderService.getOrderItems(orderId));
    }
}
