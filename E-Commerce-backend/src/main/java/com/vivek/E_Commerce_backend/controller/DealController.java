package com.vivek.E_Commerce_backend.controller;

import com.vivek.E_Commerce_backend.domain.USER_ROLE;
import com.vivek.E_Commerce_backend.modal.Deal;
import com.vivek.E_Commerce_backend.modal.User;
import com.vivek.E_Commerce_backend.response.ApiResponse;
import com.vivek.E_Commerce_backend.service.DealService;
import com.vivek.E_Commerce_backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/deals")
public class DealController {
    @Autowired
    private DealService dealService;
    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<Deal> createDeals(
            @RequestHeader("Authorization") String jwt,@RequestBody Deal deals
    ) throws Exception {
        User admin = userService.findUserByJwtToken(jwt);
        if(admin.getRole()== USER_ROLE.ROLE_ADMIN){
            Deal createdDeals=dealService.createDeal(deals);

            return new ResponseEntity<>(createdDeals, HttpStatus.ACCEPTED);
        }
        throw new Exception("wrong admin");

    }

    @GetMapping
    public ResponseEntity<List<Deal>> getDeals(@RequestHeader("Authorization") String jwt

    ) throws Exception {
        User admin = userService.findUserByJwtToken(jwt);
        if(admin.getRole()== USER_ROLE.ROLE_ADMIN){
            List<Deal> deals=dealService.getDeals();

            return new ResponseEntity<>(deals, HttpStatus.ACCEPTED);
        }
        throw new Exception("wrong admin");

    }

    @PatchMapping("/{id}")
    public ResponseEntity<Deal> updateDeal(@RequestHeader("Authorization") String jwt,
            @PathVariable Long id,
            @RequestBody Deal deal) throws Exception {

        User admin = userService.findUserByJwtToken(jwt);
        if(admin.getRole()== USER_ROLE.ROLE_ADMIN){
            Deal updatedDeal=dealService.updateDeal(deal,id);
            return ResponseEntity.ok(updatedDeal);
        }
        throw new Exception("wrong admin");

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteDeals(@RequestHeader("Authorization") String jwt,
            @PathVariable Long id
    ) throws Exception {

        User admin = userService.findUserByJwtToken(jwt);
        if(admin.getRole()== USER_ROLE.ROLE_ADMIN){
            dealService.deleteDeal(id);

            ApiResponse apiResponse=new ApiResponse();
            apiResponse.setMessage("Deal deleted");

            return new ResponseEntity<>(apiResponse, HttpStatus.ACCEPTED);
        }
        throw new Exception("wrong admin");

    }
}
