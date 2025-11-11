package com.vivek.E_Commerce_backend.repository;

import com.vivek.E_Commerce_backend.modal.Cart;
import com.vivek.E_Commerce_backend.modal.CartItem;
import com.vivek.E_Commerce_backend.modal.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartItemRepository extends JpaRepository<CartItem,Long> {
    CartItem findByCartAndProductAndSize(Cart cart, Product product, String size);
}
