package com.vivek.E_Commerce_backend.service.impl;

import com.vivek.E_Commerce_backend.modal.Order;
import com.vivek.E_Commerce_backend.modal.Seller;
import com.vivek.E_Commerce_backend.modal.Transaction;
import com.vivek.E_Commerce_backend.repository.SellerRepository;
import com.vivek.E_Commerce_backend.repository.TransactionRepository;
import com.vivek.E_Commerce_backend.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionServiceImpl implements TransactionService {
    @Autowired
    private TransactionRepository transactionRepository;
    @Autowired
    private SellerRepository sellerRepository;

    @Override
    public Transaction createTransaction(Order order) {

        Seller seller = sellerRepository.findById(order.getSellerId()).get();

        Transaction transaction = new Transaction();
        transaction.setSeller(seller);
        transaction.setCustomer(order.getUser());
        transaction.setOrder(order);
        return transactionRepository.save(transaction);
    }

    @Override
    public List<Transaction> getTransactionBySeller(Seller seller) {
        return transactionRepository.findBySellerId(seller.getId());
    }

    @Override
    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }
}
