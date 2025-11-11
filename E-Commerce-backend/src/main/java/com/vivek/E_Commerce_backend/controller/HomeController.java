package com.vivek.E_Commerce_backend.controller;

import com.vivek.E_Commerce_backend.response.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping
    public ApiResponse HomeControllerDemo(){

        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setMessage("this is our first controller");
        return apiResponse;
    }
}
