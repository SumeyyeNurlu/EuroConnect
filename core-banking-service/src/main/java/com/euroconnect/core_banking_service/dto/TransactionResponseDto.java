package com.euroconnect.core_banking_service.dto;

import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class TransactionResponseDto {
    private Long id;
    private String senderIban;
    private String receiverIban;
    private BigDecimal amount;
    private String currency;
    private LocalDateTime timestamp;
    private String status;
}