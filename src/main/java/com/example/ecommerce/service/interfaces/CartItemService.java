package com.example.ecommerce.service.interfaces;



import com.example.ecommerce.model.CartItem;

import java.util.List;
import java.util.Optional;

public interface CartItemService {
    CartItem createCartItem(CartItem cartItem);
    CartItem updateCartItem(Long id, CartItem cartItem);
    void deleteCartItem(Long id);
    Optional<CartItem> getCartItemById(Long id);
    List<CartItem> getCartItemsByCartId(Long cartId);
    List<CartItem> getCartItemsByProductId(Long productId);
    List<CartItem> getAllCartItems();
}

