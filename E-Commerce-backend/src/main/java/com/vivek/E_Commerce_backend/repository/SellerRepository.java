package com.vivek.E_Commerce_backend.repository;

import com.vivek.E_Commerce_backend.domain.AccountStatus;
import com.vivek.E_Commerce_backend.modal.Seller;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SellerRepository extends JpaRepository<Seller,Long> {
    Seller findByEmail(String email);
    List<Seller> findByAccountStatus(AccountStatus status);
}
