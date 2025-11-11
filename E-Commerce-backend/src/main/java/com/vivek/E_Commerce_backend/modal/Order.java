package com.vivek.E_Commerce_backend.modal;

import com.vivek.E_Commerce_backend.domain.OrderStatus;
import com.vivek.E_Commerce_backend.domain.PaymentStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String orderId;

    @ManyToOne
    private User user;

    private Long sellerId;  //cross-check

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> orderItems = new ArrayList<>();

    @ManyToOne
    private Address shippingAddress;

    @Embedded
    /*indicate that a class should be embedded in an entity,
     meaning its fields will be stored as part of the entity's table rather than
      being stored in a separate table.*/
    private PaymentDetails paymentDetails = new PaymentDetails();

    private double totalMrpPrice;

    private int totalSellingPrice;

    private int discount;

    private OrderStatus orderStatus;

    private int totalItem;

    private PaymentStatus paymentStatus = PaymentStatus.PENDING;

    private LocalDateTime orderDate = LocalDateTime.now();
    private LocalDateTime shippedDate = orderDate.plusDays(3);
    private LocalDateTime deliverDate = orderDate.plusDays(7);

}
