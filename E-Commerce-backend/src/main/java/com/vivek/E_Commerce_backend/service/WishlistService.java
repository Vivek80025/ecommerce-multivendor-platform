package com.vivek.E_Commerce_backend.service;

import com.vivek.E_Commerce_backend.modal.Product;
import com.vivek.E_Commerce_backend.modal.User;
import com.vivek.E_Commerce_backend.modal.Wishlist;

public interface WishlistService {
    Wishlist createWishlist(User user);

    Wishlist getWishlistByUserId(User user);

    Wishlist addProductToWishlist(User user, Product product);
}
