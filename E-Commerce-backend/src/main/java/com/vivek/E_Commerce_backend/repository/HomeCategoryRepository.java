package com.vivek.E_Commerce_backend.repository;

import com.vivek.E_Commerce_backend.modal.HomeCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HomeCategoryRepository extends JpaRepository<HomeCategory, Long> {
    boolean existsByCategoryId(String categoryId);
}
