package com.vivek.E_Commerce_backend.repository;

import com.vivek.E_Commerce_backend.modal.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category,Long> {
    Category findByCategoryId(String categoryId);
}
