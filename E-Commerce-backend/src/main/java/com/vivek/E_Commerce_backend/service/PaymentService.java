package com.vivek.E_Commerce_backend.service;

import com.razorpay.PaymentLink;
import com.razorpay.RazorpayException;
import com.stripe.exception.StripeException;
import com.vivek.E_Commerce_backend.modal.Order;
import com.vivek.E_Commerce_backend.modal.PaymentOrder;
import com.vivek.E_Commerce_backend.modal.User;

import java.util.Set;

public interface PaymentService {
    PaymentOrder createOrder(User user, Set<Order> orders);

    PaymentOrder getPaymentOrderById(Long id) throws Exception;

    PaymentOrder getPaymentOrderByPaymentLinkId(String paymentLinkId) throws Exception;

    Boolean ProceedPaymentOrder (PaymentOrder paymentOrder, String paymentId, String paymentLinkId) throws RazorpayException;

    PaymentLink createRazorpayPaymentLink(User user, Long Amount, Long orderId) throws RazorpayException;

    String createStripePaymentLink(User user, Long Amount, Long orderId) throws StripeException;
}
