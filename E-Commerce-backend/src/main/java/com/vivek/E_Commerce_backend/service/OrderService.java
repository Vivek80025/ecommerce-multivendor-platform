package com.vivek.E_Commerce_backend.service;

import com.vivek.E_Commerce_backend.domain.OrderStatus;
import com.vivek.E_Commerce_backend.modal.*;
import com.vivek.E_Commerce_backend.response.ApiResponse;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Set;

public interface OrderService {
    Set<Order> createOrder(User user, Address shippingAddress, Cart cart);
    Order findOrderById(Long id) throws Exception;

    List<Order> usersOrderHistory(Long userId);

    List<Order> sellersOrder(Long sellerId);

    Order updateOrderStatus(Long orderId, OrderStatus orderStatus) throws Exception;

    Order cancelOrder(Long orderId, User user) throws Exception;

    OrderItem getOrderItemById(Long id) throws Exception;

    void deleteOrder(Long orderId);
}
