package com.euroconnect.core_banking_service.repository;

import com.euroconnect.core_banking_service.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Database query layer for Transactions
@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    // Basic CRUD methods are inherited from JpaRepository
}