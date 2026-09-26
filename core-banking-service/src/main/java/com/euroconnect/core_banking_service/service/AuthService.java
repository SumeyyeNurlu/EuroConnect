package com.euroconnect.core_banking_service.service;

import com.euroconnect.core_banking_service.dto.AuthRequestDTO;
import com.euroconnect.core_banking_service.dto.AuthResponseDTO;

public interface AuthService {

    AuthResponseDTO login(AuthRequestDTO request);
}
