package com.vivek.E_Commerce_backend.controller;

import com.vivek.E_Commerce_backend.domain.USER_ROLE;
import com.vivek.E_Commerce_backend.modal.Cart;
import com.vivek.E_Commerce_backend.modal.Coupon;
import com.vivek.E_Commerce_backend.modal.User;
import com.vivek.E_Commerce_backend.service.CartService;
import com.vivek.E_Commerce_backend.service.CouponService;
import com.vivek.E_Commerce_backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/coupons")
public class AdminCouponController {
    @Autowired
    private CouponService couponService;
    @Autowired
    private UserService userService;
    @Autowired
    private CartService cartService;

    @PostMapping("/apply")
    public ResponseEntity<Cart> applyCoupon(
            @RequestParam String apply,
            @RequestParam String code,
            @RequestParam double orderValue,
            @RequestHeader("Authorization"
            ) String jwt
    ) throws Exception {
        User user=userService.findUserByJwtToken(jwt);
        Cart cart;

        if(apply.equals("true")){
            cart = couponService.applyCoupon(code,orderValue,user);
        }
        else {
            cart = couponService.removeCoupon(code,user);
        }

        return ResponseEntity.ok(cart);

    }


    // Admin operations

    @PostMapping("/admin/create")
    public ResponseEntity<Coupon> createCoupon(@RequestHeader("Authorization") String jwt,@RequestBody Coupon coupon) throws Exception {
        User admin = userService.findUserByJwtToken(jwt);
        if(admin.getRole()== USER_ROLE.ROLE_ADMIN){
            Coupon createdCoupon = couponService.createCoupon(coupon);
            return ResponseEntity.ok(createdCoupon);
        }
        throw  new Exception("wrong admin");
    }

    @DeleteMapping("/admin/delete/{id}")
    public ResponseEntity<?> deleteCoupon(@RequestHeader("Authorization") String jwt,@PathVariable Long id) throws Exception {
        User admin = userService.findUserByJwtToken(jwt);
        if(admin.getRole()== USER_ROLE.ROLE_ADMIN){
            couponService.deleteCoupon(id);
            return ResponseEntity.ok("Coupon deleted successfully");
        }
        throw  new Exception("wrong admin");
    }

    @GetMapping("/admin/all")
    public ResponseEntity<List<Coupon>> getAllCoupons(@RequestHeader("Authorization") String jwt) throws Exception {
        User admin = userService.findUserByJwtToken(jwt);
        if(admin.getRole()== USER_ROLE.ROLE_ADMIN){
            List<Coupon> coupons = couponService.getAllCoupons();
            return ResponseEntity.ok(coupons);
        }
        throw  new Exception("wrong admin");
    }
}
