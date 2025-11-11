package com.vivek.E_Commerce_backend.service;

import com.vivek.E_Commerce_backend.modal.CartItem;

public interface CartItemService {
    public CartItem updateCartItem(Long userId, Long id, CartItem cartItem) throws Exception;

    public void removeCartItem(Long userId,Long cartItemId) throws Exception;

    public CartItem findCartItemById(Long cartItemId) throws Exception;
}
