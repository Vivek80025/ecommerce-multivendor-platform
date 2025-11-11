package com.vivek.E_Commerce_backend.repository;

import com.vivek.E_Commerce_backend.modal.Coupon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CouponRepository extends JpaRepository<Coupon,Long> {
    Coupon findByCode(String code);
}
