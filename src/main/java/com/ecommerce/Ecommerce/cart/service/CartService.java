
package com.ecommerce.Ecommerce.cart.service;

import com.ecommerce.Ecommerce.cart.entity.Cart;
import com.ecommerce.Ecommerce.cart.entity.CartItem;
import com.ecommerce.Ecommerce.cart.repository.CartRepository;
import com.ecommerce.Ecommerce.cart.repository.CartItemRepository;

import com.ecommerce.Ecommerce.customer.entity.User;
import com.ecommerce.Ecommerce.customer.repository.UserRepository;

import com.ecommerce.Ecommerce.product.entity.Product;
import com.ecommerce.Ecommerce.product.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartRepository cartRepository;
    private final UserRepository userRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;

    // Get or create customer's cart
    public Cart getOrCreateCart() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("Customer not found"));

        return cartRepository.findByUserId(user.getId())
                .orElseGet(() -> cartRepository.save(
                        Cart.builder()
                                .userId(user.getId())
                                .createdAt(LocalDateTime.now())
                                .build()
                ));
    }

    // Add product to cart
    @Transactional
    public CartItem addProduct(Long productId, Integer quantity) {

        if (quantity == null || quantity <= 0) {
            throw new IllegalArgumentException(
                    "Quantity must be greater than zero");
        }

        Cart cart = getOrCreateCart();

        Product product = productRepository.findById(productId)
                .orElseThrow(() ->
                        new RuntimeException("Product not found"));

        CartItem cartItem = cartItemRepository
                .findByCartIdAndProductId(
                        cart.getCartId(), productId)
                .orElse(null);

        int newQuantity = quantity;

        if (cartItem != null) {
            newQuantity += cartItem.getQuantity();
        }

        if (newQuantity > product.getStockQuantity()) {
            throw new IllegalArgumentException(
                    "Insufficient product stock");
        }

        if (cartItem == null) {
            cartItem = CartItem.builder()
                    .cartId(cart.getCartId())
                    .productId(productId)
                    .quantity(quantity)
                    .build();
        } else {
            cartItem.setQuantity(newQuantity);
        }

        return cartItemRepository.save(cartItem);
    }

    // View cart items
    public List<CartItem> getCartItems() {

        Cart cart = getOrCreateCart();

        return cartItemRepository.findByCartId(cart.getCartId());
    }

    // Update product quantity
    @Transactional
    public CartItem updateQuantity(Long productId, Integer quantity) {

        if (quantity == null || quantity <= 0) {
            throw new IllegalArgumentException(
                    "Quantity must be greater than zero");
        }

        Cart cart = getOrCreateCart();

        CartItem cartItem = cartItemRepository
                .findByCartIdAndProductId(
                        cart.getCartId(), productId)
                .orElseThrow(() ->
                        new RuntimeException("Cart item not found"));

        Product product = productRepository.findById(productId)
                .orElseThrow(() ->
                        new RuntimeException("Product not found"));

        if (quantity > product.getStockQuantity()) {
            throw new IllegalArgumentException(
                    "Insufficient product stock");
        }

        cartItem.setQuantity(quantity);

        return cartItemRepository.save(cartItem);
    }

    // Remove product from cart
    @Transactional
    public void removeProduct(Long productId) {

        Cart cart = getOrCreateCart();

        CartItem cartItem = cartItemRepository
                .findByCartIdAndProductId(
                        cart.getCartId(), productId)
                .orElseThrow(() ->
                        new RuntimeException("Cart item not found"));

        cartItemRepository.delete(cartItem);
    }

    // Calculate cart total
    public BigDecimal calculateCartTotal() {

        List<CartItem> cartItems = getCartItems();

        BigDecimal total = BigDecimal.ZERO;

        for (CartItem item : cartItems) {

            Product product = productRepository.findById(item.getProductId())
                    .orElseThrow(() ->
                            new RuntimeException("Product not found"));

            BigDecimal itemTotal = product.getPrice()
                    .multiply(BigDecimal.valueOf(item.getQuantity()));

            total = total.add(itemTotal);
        }

        return total;
    }
}
