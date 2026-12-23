package com.budget.repository;

import com.budget.model.Transaction;
import com.budget.model.TransactionType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByType(TransactionType type);
    List<Transaction> findByCategoryIgnoreCase(String category);
}
