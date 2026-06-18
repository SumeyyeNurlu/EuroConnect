package com.euroconnect.core_banking_service.repository;

import com.euroconnect.core_banking_service.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

// Database query layer for Accounts
@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {
    
    // Spring will automatically generate: SELECT * FROM accounts WHERE iban = ?
    Optional<Account> findByIban(String iban);
}