package com.vivek.E_Commerce_backend.controller;

import com.vivek.E_Commerce_backend.dto.RevenueChart;
import com.vivek.E_Commerce_backend.modal.Seller;
import com.vivek.E_Commerce_backend.service.RevenueService;
import com.vivek.E_Commerce_backend.service.SellerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/seller/revenue/chart")
public class RevenueController
{
    @Autowired
    private RevenueService revenueService;

    @Autowired
    private SellerService sellerService;

    @GetMapping()
    public ResponseEntity<List<RevenueChart>> getRevenueChart(
            @RequestParam(defaultValue = "today") String type,
            @RequestHeader("Authorization") String jwt) throws  Exception {
        Seller seller = sellerService.getSellerProfile(jwt);
        List<RevenueChart> revenue = revenueService
                .getRevenueChartByType(type, seller.getId());
        return ResponseEntity.ok(revenue);
    }
}
