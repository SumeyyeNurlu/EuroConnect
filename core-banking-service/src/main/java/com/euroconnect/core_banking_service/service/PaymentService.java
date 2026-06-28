package com.euroconnect.core_banking_service.service;

import com.euroconnect.core_banking_service.dto.TransactionResponseDto;
import java.math.BigDecimal;

public interface PaymentService {

    // interface method to execute a transfer between two accounts
    TransactionResponseDto executeTransfer(String senderIban, String receiverIban, BigDecimal amount);
}