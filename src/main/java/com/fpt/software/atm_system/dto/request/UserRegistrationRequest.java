package com.fpt.software.atm_system.dto.request;

import lombok.Data;

@Data
public class UserRegistrationRequest {
    private String fullName;
    private String gender;
    private String address;
    private String phoneNumber;
    private String email;

    private String cardNumber;
    private String pin;
}
