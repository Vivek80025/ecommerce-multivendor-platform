package com.vivek.E_Commerce_backend.service;

import com.vivek.E_Commerce_backend.modal.Seller;
import com.vivek.E_Commerce_backend.modal.SellerReport;

public interface SellerReportService {
    SellerReport getSellerReport(Seller seller);
    SellerReport updateSellerReport(SellerReport sellerReport);
}
