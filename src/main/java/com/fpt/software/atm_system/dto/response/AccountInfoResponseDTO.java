package com.fpt.software.atm_system.dto.response;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class AccountInfoResponseDTO {
    private Long id;
    private BigDecimal balance;
    private String currency;
    private List<CardInfoResponseDTO> cards;
}
