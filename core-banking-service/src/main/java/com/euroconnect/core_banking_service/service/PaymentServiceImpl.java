package com.euroconnect.core_banking_service.service;

import com.euroconnect.core_banking_service.dto.TransactionResponseDto;
import com.euroconnect.core_banking_service.entity.Account;
import com.euroconnect.core_banking_service.entity.Transaction;
import com.euroconnect.core_banking_service.repository.AccountRepository;
import com.euroconnect.core_banking_service.repository.TransactionRepository;

import lombok.RequiredArgsConstructor; //lombok is for automatically generating constructors, getters, setters    
import org.springframework.stereotype.Service; 
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service // Marks this class as a Spring service component (business logic layer)
@RequiredArgsConstructor // Automatically injects final fields (repositories) via constructor
public class PaymentServiceImpl implements PaymentService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;

    @Override
    @Transactional // Ensures ACID principles (Rollback database if any error occurs)
    public TransactionResponseDto executeTransfer(String senderIban, String receiverIban, BigDecimal amount) {
        
        // 1. Validation: Amount must be greater than zero
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Transfer amount must be greater than zero");
        }

        // 2. Validation: Find sender account
        Account senderAccount = accountRepository.findByIban(senderIban)
                .orElseThrow(() -> new IllegalArgumentException("Sender account not found"));

        // 3. Validation: Find receiver account
        Account receiverAccount = accountRepository.findByIban(receiverIban)
                .orElseThrow(() -> new IllegalArgumentException("Receiver account not found"));

        // 4. Validation: Currency match check
        if (!senderAccount.getCurrency().equals(receiverAccount.getCurrency())) {
            throw new IllegalArgumentException("Currency mismatch! Multi-currency transfers are not supported yet");
        }

        // 5. Validation: Sufficient balance check
        if (senderAccount.getBalance().compareTo(amount) < 0) {
            throw new IllegalArgumentException("Insufficient balance for this transfer");
        }

        // 6. Execution: Update account balances
        senderAccount.setBalance(senderAccount.getBalance().subtract(amount)); 
        receiverAccount.setBalance(receiverAccount.getBalance().add(amount));



        // Save updated accounts back to database
        accountRepository.save(senderAccount);
        accountRepository.save(receiverAccount);



// 7. Ledger: Record the transaction history
        Transaction transaction = Transaction.builder()
                .senderAccount(senderAccount)
                .receiverAccount(receiverAccount)
                .amount(amount)
                .status("SUCCESS")
                .timestamp(LocalDateTime.now())
                .build();

        // ÖNCE veritabanına ham işlemi kaydediyoruz
        Transaction savedTransaction = transactionRepository.save(transaction);

        // SONRA dış dünyaya döneceğimiz pırıl pırıl makbuzu (DTO) hazırlayıp dönüyoruz
        return TransactionResponseDto.builder()
                .id(savedTransaction.getId())
                .senderIban(savedTransaction.getSenderAccount().getIban())
                .receiverIban(savedTransaction.getReceiverAccount().getIban())
                .amount(savedTransaction.getAmount())
                .timestamp(savedTransaction.getTimestamp())
                .status("SUCCESS")
                .build();
    }
}