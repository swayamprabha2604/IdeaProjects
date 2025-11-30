package com.example.service;

import com.example.entity.*;
import com.example.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepo;

    public void requestBorrow(User user, Book book) {
        Transaction tx = new Transaction();
        tx.setUser(user);
        tx.setBook(book);
        tx.setBorrowDate(LocalDate.now());
        tx.setStatus(Transaction.Status.PENDING);
        transactionRepo.save(tx);
    }

    public void requestReturn(Long id) {
        Transaction tx = transactionRepo.findById(id).orElseThrow();
        tx.setReturnDate(LocalDate.now());
        tx.setStatus(Transaction.Status.RETURN_REQUESTED);
        transactionRepo.save(tx);
    }

    public List<Transaction> getUserTransactions(User user) {
        return transactionRepo.findByUser(user);
    }

    public List<Transaction> getAllPending() {
        return transactionRepo.findByStatus(Transaction.Status.PENDING);
    }

    public void approve(Long id) {
        Transaction tx = transactionRepo.findById(id).orElseThrow();
        tx.setStatus(Transaction.Status.APPROVED);
        transactionRepo.save(tx);
    }

    public void approveReturn(Long id) {
        Transaction tx = transactionRepo.findById(id).orElseThrow();
        tx.setStatus(Transaction.Status.RETURNED);
        transactionRepo.save(tx);
    }

    public void reject(Long id) {
        Transaction tx = transactionRepo.findById(id).orElseThrow();
        tx.setStatus(Transaction.Status.REJECTED);
        transactionRepo.save(tx);
    }
}
