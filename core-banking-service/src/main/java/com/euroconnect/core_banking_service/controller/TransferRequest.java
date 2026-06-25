package com.euroconnect.core_banking_service.controller;

import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;


@Getter
@Setter
public class TransferRequest {
    private String senderIban;
    private String receiverIban;
    private BigDecimal amount;
}