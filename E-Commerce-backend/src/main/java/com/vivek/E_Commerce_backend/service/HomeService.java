package com.vivek.E_Commerce_backend.service;

import com.vivek.E_Commerce_backend.modal.Home;
import com.vivek.E_Commerce_backend.modal.HomeCategory;

import java.util.List;

public interface HomeService {
    Home createHomePageData(List<HomeCategory> categories);
}
