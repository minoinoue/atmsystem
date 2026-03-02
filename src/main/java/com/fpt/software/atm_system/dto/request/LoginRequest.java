package com.fpt.software.atm_system.dto.request;

import lombok.Data;

@Data
public class LoginRequest {
    private String username;
    private String password;
}
