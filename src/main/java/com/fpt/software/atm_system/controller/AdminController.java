package com.fpt.software.atm_system.controller;

import com.fpt.software.atm_system.dto.request.PasswordChangeRequest;
import com.fpt.software.atm_system.dto.request.PinResetRequestDTO;
import com.fpt.software.atm_system.dto.request.UserRegistrationRequest;
import com.fpt.software.atm_system.dto.request.UserUpdateRequestDTO;
import com.fpt.software.atm_system.dto.response.TransactionHistoryResponse;
import com.fpt.software.atm_system.dto.response.UserListResponseDTO;
import com.fpt.software.atm_system.dto.response.UserResponseDTO;
import com.fpt.software.atm_system.dto.response.UserUpdateResponseDTO;
import com.fpt.software.atm_system.service.iAdminService;
import com.fpt.software.atm_system.service.iTransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {
    private final iAdminService adminService;
    private final iTransactionService transactionService;

    @PostMapping("/create-user")
    public ResponseEntity<UserResponseDTO> createUser(@RequestBody UserRegistrationRequest req) {

        UserResponseDTO response = adminService.createUser(req);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/update-user/{cardNumber}")
    public ResponseEntity<UserUpdateResponseDTO> updateUser(
            @PathVariable String cardNumber,
            @RequestBody UserUpdateRequestDTO req) {

        UserUpdateResponseDTO response = adminService.updateUser(cardNumber, req);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/change-password")
    public ResponseEntity<?> changePassword(
            @RequestBody PasswordChangeRequest req,
            Authentication authentication) {
        //get user information from token
        String currentUsername = authentication.getName();
        adminService.changePassword(currentUsername, req);

        return ResponseEntity.ok("Đổi mật khẩu thành công. Vui lòng đăng nhập lại!");
    }

    @PutMapping("/reset-pin")
    public ResponseEntity<?> resetPin(@RequestBody PinResetRequestDTO req) {
        adminService.resetCardPin(req);
        return ResponseEntity.ok("Đổi mã PIN thẻ ATM thành công!");
    }

    @GetMapping("/users")
    public ResponseEntity<List<UserListResponseDTO>> getAllUsers() {
        List<UserListResponseDTO> users = adminService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    @GetMapping("/reports/transactions/{cardNumber}")
    public ResponseEntity<List<TransactionHistoryResponse>> getCardTransactions(@PathVariable String cardNumber) {
        List<TransactionHistoryResponse> reports = adminService.getCardReports(cardNumber);
        return ResponseEntity.ok(reports);
    }
}
