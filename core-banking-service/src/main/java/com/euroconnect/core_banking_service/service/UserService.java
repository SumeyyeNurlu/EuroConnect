package com.euroconnect.core_banking_service.service;

import com.euroconnect.core_banking_service.dto.UserResponseDto;
import com.euroconnect.core_banking_service.entity.User;
import java.util.List;

public interface UserService {
    UserResponseDto createUser(User user);
    List<UserResponseDto> getAllUsers();
    UserResponseDto getUserById(Long id);
}