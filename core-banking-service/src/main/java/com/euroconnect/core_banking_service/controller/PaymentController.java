package com.euroconnect.core_banking_service.controller;

import com.euroconnect.core_banking_service.dto.TransactionResponseDto;
import com.euroconnect.core_banking_service.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/payments") // Base URL for all payment endpoints
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    // Endpoint to trigger a money transfer
    @PostMapping("/transfer")
    public ResponseEntity<TransactionResponseDto> transferMoney(@RequestBody TransferRequest request) {
        
        // Delegate the business logic to the service layer
        TransactionResponseDto transactionDto = paymentService.executeTransfer(
                request.getSenderIban(),
                request.getReceiverIban(),
                request.getAmount()
        );

        // Return 200 OK status along with the created transaction ledger
        return ResponseEntity.ok(transactionDto);
    }
}