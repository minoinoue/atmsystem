package com.fpt.software.atm_system.dto.request;

import lombok.Data;

@Data
public class PinResetRequestDTO {
    private String cardNumber;
    private String oldPin;
    private String newPin;
    private String confirmNewPin;
}
