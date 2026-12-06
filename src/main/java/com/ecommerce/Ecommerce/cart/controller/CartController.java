
package com.ecommerce.Ecommerce.cart.controller;

import com.ecommerce.Ecommerce.cart.entity.CartItem;
import com.ecommerce.Ecommerce.cart.service.CartService;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    // Add product to cart
    @PostMapping("/items")
    public ResponseEntity<CartItem> addProduct(
            @RequestBody Map<String, Object> request) {

        Long productId = Long.valueOf(
                request.get("productId").toString());

        Integer quantity = Integer.valueOf(
                request.get("quantity").toString());

        return ResponseEntity.ok(
                cartService.addProduct(productId, quantity));
    }

    // View cart items
    @GetMapping
    public ResponseEntity<List<CartItem>> getCartItems() {
        return ResponseEntity.ok(cartService.getCartItems());
    }

    // Update product quantity
    @PutMapping("/items/{productId}")
    public ResponseEntity<CartItem> updateQuantity(
            @PathVariable Long productId,
            @RequestBody Map<String, Integer> request) {

        Integer quantity = request.get("quantity");

        return ResponseEntity.ok(
                cartService.updateQuantity(productId, quantity));
    }

    // Remove product from cart
    @DeleteMapping("/items/{productId}")
    public ResponseEntity<Map<String, String>> removeProduct(
            @PathVariable Long productId) {

        cartService.removeProduct(productId);

        return ResponseEntity.ok(
                Map.of("message", "Product removed from cart"));
    }

    // Calculate cart total
    @GetMapping("/total")
    public ResponseEntity<Map<String, BigDecimal>> getCartTotal() {

        BigDecimal total = cartService.calculateCartTotal();

        return ResponseEntity.ok(
                Map.of("total", total));
    }
}
