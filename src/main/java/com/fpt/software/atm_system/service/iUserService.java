package com.fpt.software.atm_system.service;

import com.fpt.software.atm_system.dto.request.UserRegistrationRequest;
import com.fpt.software.atm_system.dto.request.UserUpdateRequestDTO;
import com.fpt.software.atm_system.entity.User;

import java.util.List;

public interface iUserService {
    User createUser(UserRegistrationRequest req);
    User updateUser(String cardNumber, UserUpdateRequestDTO dto);
    List<User> findAllUsers();
}
