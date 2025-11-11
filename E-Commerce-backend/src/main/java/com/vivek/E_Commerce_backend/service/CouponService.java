package com.vivek.E_Commerce_backend.service;

import com.vivek.E_Commerce_backend.modal.Cart;
import com.vivek.E_Commerce_backend.modal.Coupon;
import com.vivek.E_Commerce_backend.modal.User;

import java.util.List;

public interface CouponService {
    Cart applyCoupon(String code, double orderValue, User user) throws Exception;
    Cart removeCoupon(String code, User user) throws Exception;
    Coupon createCoupon(Coupon coupon);
    void deleteCoupon(Long couponId) throws Exception;
    List<Coupon> getAllCoupons();

    Coupon getCouponById(Long couponId) throws Exception;
}
