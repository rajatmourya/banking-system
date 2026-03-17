package com.bankingsystem.Transaction_Service.service;

import com.bankingsystem.Transaction_Service.model.Transaction;
import com.bankingsystem.Transaction_Service.model.TransactionStatus;
import com.bankingsystem.Transaction_Service.model.TransactionType;
import com.bankingsystem.Transaction_Service.repository.TransactionRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class TransactionServiceImp implements TransactionService{

    @Autowired
    private TransactionRepository repo;

    @Autowired
    private AccountService accountService;

    @Override
    public Transaction deposit(Long accountId, Double amount) {
        if (amount == null || amount <= 0) {
            throw new RuntimeException("Invalid deposit amount");
        }

        // Update balance
        accountService.addBalance(accountId, amount);

        // Create transaction
        Transaction txn = new Transaction();
        txn.setAccountId(accountId);
        txn.setType(TransactionType.DEPOSIT);
        txn.setAmount(amount);
        txn.setDate(LocalDateTime.now());
        txn.setStatus(TransactionStatus.SUCCESS);

        return repo.save(txn);
    }

    @Override
    public Transaction withdraw(Long accountId, Double amount) {
        if (amount == null || amount <= 0) {
            throw new RuntimeException("Invalid deposit amount");
        }

        // Check balance
        double balance = accountService.getBalance(accountId);
        if (balance < amount) {
            throw new RuntimeException("Insufficient balance");
        }

        // Deduct balance
        accountService.deductBalance(accountId, amount);

        Transaction txn = new Transaction();
        txn.setAccountId(accountId);
        txn.setType(TransactionType.WITHDRAW);
        txn.setAmount(amount);
        txn.setDate(LocalDateTime.now());
        txn.setStatus(TransactionStatus.SUCCESS);

        return repo.save(txn);
    }

    @Override
    public Transaction transfer(Long senderId, Long receiverId, Double amount) {
        if (amount == null || amount <= 0) {
            throw new RuntimeException("Invalid transfer amount");
        }

        if (senderId.equals(receiverId)) {
            throw new RuntimeException("Sender and Receiver cannot be same");
        }

        // Check sender balance
        double senderBalance = accountService.getBalance(senderId);
        if (senderBalance < amount) {
            throw new RuntimeException("Insufficient balance");
        }

        // Perform transfer (atomic due to @Transactional)
        accountService.deductBalance(senderId, amount);
        accountService.addBalance(receiverId, amount);

        Transaction txn = new Transaction();
        txn.setAccountId(senderId);
        txn.setReceiverAccountId(receiverId);
        txn.setType(TransactionType.TRANSFER);
        txn.setAmount(amount);
        txn.setDate(LocalDateTime.now());
        txn.setStatus(TransactionStatus.SUCCESS);

        return repo.save(txn);
    }

    @Override
    public List<Transaction> getTransactionHistory(Long accountId) {
        if (accountId == null) {
            throw new RuntimeException("Account ID cannot be null");
        }

        return repo.findByAccountId(accountId);
    }
}
