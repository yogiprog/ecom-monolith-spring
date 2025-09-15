package com.example.ecommerce.service.interfaces;

import com.example.ecommerce.model.Cart;

import java.util.List;
import java.util.Optional;

public interface CartService {
    Cart createCart(Cart cart);

    Cart updateCart(Long id, Cart cart);

    void deleteCart(Long id);

    Optional<Cart> getCartById(Long id);

    Optional<Cart> getCartByUserId(Long userId);

    List<Cart> getAllCarts();
}
