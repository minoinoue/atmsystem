package com.fpt.software.atm_system.dto.response;

import lombok.Data;

@Data
public class UserListResponseDTO {
    private Long id;
    private String fullName;
    private String email;
    private String phoneNumber;
    private String status;
    private AccountInfoResponseDTO account;
}
