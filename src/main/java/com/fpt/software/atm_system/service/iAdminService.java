package com.fpt.software.atm_system.service;

import com.fpt.software.atm_system.dto.request.PasswordChangeRequest;
import com.fpt.software.atm_system.dto.request.PinResetRequestDTO;
import com.fpt.software.atm_system.dto.request.UserRegistrationRequest;
import com.fpt.software.atm_system.dto.request.UserUpdateRequestDTO;
import com.fpt.software.atm_system.dto.response.TransactionHistoryResponse;
import com.fpt.software.atm_system.dto.response.UserListResponseDTO;
import com.fpt.software.atm_system.dto.response.UserResponseDTO;
import com.fpt.software.atm_system.dto.response.UserUpdateResponseDTO;
import com.fpt.software.atm_system.entity.IDCard;
import com.fpt.software.atm_system.entity.User;

import java.util.List;

public interface iAdminService {
    UserResponseDTO createUser(UserRegistrationRequest req);
    UserUpdateResponseDTO updateUser(String cardNumber, UserUpdateRequestDTO dto);
    void changePassword(String username, PasswordChangeRequest req);
    void resetCardPin(PinResetRequestDTO req);
    List<UserListResponseDTO> getAllUsers();
    List<TransactionHistoryResponse> getCardReports(String cardNumber);
}
