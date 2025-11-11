package com.vivek.E_Commerce_backend.repository;

import com.vivek.E_Commerce_backend.modal.Deal;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DealRepository extends JpaRepository<Deal,Long> {
}
