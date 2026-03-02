package com.fpt.software.atm_system.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserUpdateResponseDTO {
    private Long id;
    private String fullName;
    private String address;
    private String phoneNumber;
    private String email;
    private String message;
}
