package com.fpt.software.atm_system.dto.response;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class TransactionHistoryResponse {
    private LocalDateTime date;
    private BigDecimal debited;
    private BigDecimal credited;
    private String particulars;
}
