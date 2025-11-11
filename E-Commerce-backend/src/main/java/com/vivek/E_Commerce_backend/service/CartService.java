package com.vivek.E_Commerce_backend.service;

import com.vivek.E_Commerce_backend.modal.Cart;
import com.vivek.E_Commerce_backend.modal.CartItem;
import com.vivek.E_Commerce_backend.modal.Product;
import com.vivek.E_Commerce_backend.modal.User;

public interface CartService {
    public CartItem addCartItem(User user,
                                Product product,
                                String size,
                                int quantity);

    public Cart findUserCart(User user);
}
