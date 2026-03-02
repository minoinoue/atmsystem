package com.fpt.software.atm_system.dto.request;

import lombok.Data;

@Data
public class UserUpdateRequestDTO {
    private String fullName;
    private String address;
    private String phoneNumber;
    private String email;
}
