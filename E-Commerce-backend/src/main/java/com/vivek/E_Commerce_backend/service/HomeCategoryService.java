package com.vivek.E_Commerce_backend.service;

import com.vivek.E_Commerce_backend.modal.HomeCategory;

import java.util.List;

public interface HomeCategoryService {
    HomeCategory createHomeCategory(HomeCategory categories);
    List<HomeCategory> createCategories(List<HomeCategory> categories);
    List<HomeCategory> getAllHomeCategories();
    HomeCategory updateHomeCategory(HomeCategory categories,Long id) throws Exception;
}
