package com.vivek.E_Commerce_backend.repository;

import com.vivek.E_Commerce_backend.modal.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
}
