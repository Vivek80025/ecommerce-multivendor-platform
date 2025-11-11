package com.vivek.E_Commerce_backend.controller;

import com.vivek.E_Commerce_backend.modal.Order;
import com.vivek.E_Commerce_backend.modal.Seller;
import com.vivek.E_Commerce_backend.modal.Transaction;
import com.vivek.E_Commerce_backend.service.SellerService;
import com.vivek.E_Commerce_backend.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @Autowired
    private SellerService sellerService;

//    @PostMapping
//    public ResponseEntity<Transaction> createTransaction(@RequestBody Order order) {
//        Transaction transaction = transactionService.createTransaction(order);
//        return ResponseEntity.ok(transaction);
//    }

    @GetMapping("/seller")
    public ResponseEntity<List<Transaction>> getTransactionBySeller(
            @RequestHeader("Authorization") String jwt) throws Exception {
        Seller seller=sellerService.getSellerProfile(jwt);

        List<Transaction> transactions = transactionService.getTransactionBySeller(seller);
        return ResponseEntity.ok(transactions);
    }

    @GetMapping
    public ResponseEntity<List<Transaction>> getAllTransactions() {
        List<Transaction> transactions = transactionService.getAllTransactions();
        return ResponseEntity.ok(transactions);
    }
}
