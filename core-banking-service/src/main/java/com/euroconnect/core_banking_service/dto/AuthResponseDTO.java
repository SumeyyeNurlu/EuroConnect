package com.euroconnect.core_banking_service.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AuthResponseDTO {

    private String token;
    private String tokenType;
    private long expiresIn;
}
