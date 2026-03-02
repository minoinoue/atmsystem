package com.fpt.software.atm_system.service.impl;

import com.fpt.software.atm_system.dto.request.PasswordChangeRequest;
import com.fpt.software.atm_system.dto.request.PinResetRequestDTO;
import com.fpt.software.atm_system.dto.request.UserRegistrationRequest;
import com.fpt.software.atm_system.dto.request.UserUpdateRequestDTO;
import com.fpt.software.atm_system.dto.response.*;
import com.fpt.software.atm_system.entity.Account;
import com.fpt.software.atm_system.entity.Admin;
import com.fpt.software.atm_system.entity.IDCard;
import com.fpt.software.atm_system.entity.User;
import com.fpt.software.atm_system.repository.adminRepository;
import com.fpt.software.atm_system.service.*;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdminServiceImpl implements iAdminService {
    private final adminRepository adminRepo;
    private final iAccountService accountService;
    private final iIDCardService idCardService;
    private final iUserService userService;
    private final PasswordEncoder passwordEncoder;
    private final iTransactionService transactionService;

    @Autowired
    public AdminServiceImpl(iTransactionService transactionService, PasswordEncoder passwordEncoder, adminRepository adminRepo, iUserService userService, iAccountService accountService, iIDCardService idCardService){
        this.accountService = accountService;
        this.idCardService = idCardService;
        this.userService = userService;
        this.adminRepo = adminRepo;
        this.passwordEncoder = passwordEncoder;
        this.transactionService = transactionService;
    }

    @Override
    @Transactional
    public UserResponseDTO createUser(UserRegistrationRequest req) {

        User savedUser = userService.createUser(req);

        Account savedAccount = accountService.createAccount(savedUser);

        IDCard savedCard = idCardService.issueNewCard(savedAccount, req.getCardNumber(), req.getPin());
        return new UserResponseDTO(
                savedUser.getId(),
                savedUser.getFullName(),
                savedCard.getCardNumber(),
                req.getPin(),
                "Tạo tài khoản thành công!"
        );
    }

    @Override
    @Transactional
    public UserUpdateResponseDTO updateUser(String cardNumber, UserUpdateRequestDTO dto) {
        User updatedUser = userService.updateUser(cardNumber, dto);

        return new UserUpdateResponseDTO(
                updatedUser.getId(),
                updatedUser.getFullName(),
                updatedUser.getAddress(),
                updatedUser.getPhoneNumber(),
                updatedUser.getEmail(),
                "Cập nhật thông tin người dùng thành công!"
        );
    }

    @Override
    @Transactional
    public void changePassword(String username, PasswordChangeRequest req) {
        Admin admin = adminRepo.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Không tìm thấy tài khoản admin"));

        if (!passwordEncoder.matches(req.getOldPassword(), admin.getPassword())) {
            throw new RuntimeException("Mật khẩu cũ không chính xác!");
        }

        if (!req.getNewPassword().equals(req.getConfirmNewPassword())) {
            throw new RuntimeException("Mật khẩu mới và xác nhận không khớp!");
        }

        admin.setPassword(passwordEncoder.encode(req.getNewPassword()));
        adminRepo.save(admin);
    }

    @Override
    @Transactional
    public void resetCardPin(PinResetRequestDTO dto) {
        idCardService.resetPin(dto);
    }

    @Override
    public List<UserListResponseDTO> getAllUsers() {
        List<User> users = userService.findAllUsers();

        return users.stream().map(user -> {
            UserListResponseDTO userDTO = new UserListResponseDTO();
            userDTO.setId(user.getId());
            userDTO.setFullName(user.getFullName());
            userDTO.setEmail(user.getEmail());
            userDTO.setPhoneNumber(user.getPhoneNumber());
            userDTO.setStatus(user.getStatus().toString());

            if (user.getAccount() != null) {
                AccountInfoResponseDTO accDTO = new AccountInfoResponseDTO();
                accDTO.setId(user.getAccount().getId());
                accDTO.setBalance(user.getAccount().getBalance());
                accDTO.setCurrency(user.getAccount().getCurrency());

                List<CardInfoResponseDTO> cardDTOs = user.getAccount().getIdCards().stream().map(card -> {
                    CardInfoResponseDTO cDTO = new CardInfoResponseDTO();
                    cDTO.setCardNumber(card.getCardNumber());
                    cDTO.setPin(card.getPin());
                    return cDTO;
                }).collect(Collectors.toList());

                accDTO.setCards(cardDTOs);
                userDTO.setAccount(accDTO);
            }
            return userDTO;
        }).collect(Collectors.toList());
    }

    @Override
    public List<TransactionHistoryResponse> getCardReports(String cardNumber) {
        return transactionService.getRecentTransactions(cardNumber);
    }
}
