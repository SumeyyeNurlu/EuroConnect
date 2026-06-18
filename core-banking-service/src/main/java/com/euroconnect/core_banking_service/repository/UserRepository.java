package com.euroconnect.core_banking_service.repository;

import com.euroconnect.core_banking_service.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

// Database query layer for Users
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    // Spring will automatically generate: SELECT * FROM users WHERE email = ?
    Optional<User> findByEmail(String email);
}