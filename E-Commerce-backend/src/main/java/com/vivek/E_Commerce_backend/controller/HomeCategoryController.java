package com.vivek.E_Commerce_backend.controller;

import com.vivek.E_Commerce_backend.domain.USER_ROLE;
import com.vivek.E_Commerce_backend.modal.Home;
import com.vivek.E_Commerce_backend.modal.HomeCategory;
import com.vivek.E_Commerce_backend.modal.User;
import com.vivek.E_Commerce_backend.service.HomeCategoryService;
import com.vivek.E_Commerce_backend.service.HomeService;
import com.vivek.E_Commerce_backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class HomeCategoryController {

    @Autowired
    private HomeCategoryService homeCategoryService;
    @Autowired
    private HomeService homeService;
    @Autowired
    private UserService userService;

    @PostMapping("/home/categories")
    public ResponseEntity<Home> createHomeCategories(
            @RequestBody List<HomeCategory> homeCategories
    ) throws Exception {
            List<HomeCategory> categories = homeCategoryService.createCategories(homeCategories);
            Home home=homeService.createHomePageData(categories);
            return new ResponseEntity<>(home, HttpStatus.ACCEPTED);

    }

    @GetMapping("/admin/home-category")
    public ResponseEntity<List<HomeCategory>> getHomeCategories(
    ) throws Exception {
            List<HomeCategory> categories=homeCategoryService.getAllHomeCategories();
            return ResponseEntity.ok(categories);

    }

    @PatchMapping("/admin/home-category/{id}")
    public ResponseEntity<HomeCategory> updateHomeCategory(
            @PathVariable Long id,
            @RequestBody HomeCategory homeCategory) throws Exception {
            HomeCategory updatedCategory=homeCategoryService.updateHomeCategory(homeCategory,id);
            return ResponseEntity.ok(updatedCategory);

    }
}
