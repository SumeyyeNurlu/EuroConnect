package com.euroconnect.core_banking_service.config;

import com.euroconnect.core_banking_service.entity.Account;
import com.euroconnect.core_banking_service.entity.User;
import com.euroconnect.core_banking_service.repository.AccountRepository;
import com.euroconnect.core_banking_service.repository.UserRepository;


import org.springframework.boot.CommandLineRunner; //run code on application startup
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

// Pre-populate database with international test data on startup
@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final AccountRepository accountRepository;
    private final PasswordEncoder passwordEncoder;

    // Dependency Injection via constructor
    public DataInitializer(UserRepository userRepository, AccountRepository accountRepository,
                           PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.accountRepository = accountRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        // Seed test data only if the database is completely empty
        if (userRepository.count() == 0) {
            
            // 1. Create User 1 (Emma Doe - International/EU Profile)
            User emma = User.builder()
                    .firstName("Emma")
                    .lastName("Doe")
                    .email("emma.doe@euroconnect.com")
                    .password(passwordEncoder.encode("EuroConnect123!"))
                    .role("ROLE_USER")
                    .build();
            userRepository.save(emma);

            // Create a Euro (EUR) account with a German (DE) IBAN structure
            Account emmaAccount = Account.builder()
                    .user(emma)
                    .iban("DE89370400440532013000") // German IBAN format
                    .balance(new BigDecimal("5000.00")) // Initial balance: 5000 EUR
                    .currency("EUR")
                    .build();
            accountRepository.save(emmaAccount);

            // 2. Create User 2 (Ahmet Nurlu - Multi-currency/TR Profile)
            User ahmet = User.builder()
                    .firstName("Ahmet")
                    .lastName("Nurlu")
                    .email("ahmet.nurlu@euroconnect.com")
                    .password(passwordEncoder.encode("EuroConnect123!"))
                    .role("ROLE_USER")
                    .build();
            userRepository.save(ahmet);

            // Create a Turkish Lira (TRY) account with a Turkish (TR) IBAN structure
            Account ahmetAccount = Account.builder()
                    .user(ahmet)
                    .iban("TR120006200000000001234567") // Turkish IBAN format
                    .balance(new BigDecimal("30000.00")) // Initial balance: 30000 TRY
                    .currency("TRY")
                    .build();
            accountRepository.save(ahmetAccount);

            System.out.println(">> International test data has been successfully seeded into the database!");
        }
    }
}