package com.bankingsystem.Transaction_Service.service;

import com.bankingsystem.Transaction_Service.model.Transaction;

import java.util.List;

public interface TransactionService {
    Transaction deposit(Long accountId, Double amount);

    Transaction withdraw(Long accountId, Double amount);

    Transaction transfer(Long senderId, Long receiverId, Double amount);

    List<Transaction> getTransactionHistory(Long accountId);
}
