package com.vivek.E_Commerce_backend.service;

import com.vivek.E_Commerce_backend.modal.Order;
import com.vivek.E_Commerce_backend.modal.Seller;
import com.vivek.E_Commerce_backend.modal.Transaction;

import java.util.List;

public interface TransactionService {

    Transaction createTransaction(Order order);
    List<Transaction> getTransactionBySeller(Seller seller);
    List<Transaction>getAllTransactions();
}
