package com.fpt.software.atm_system.service;

import com.fpt.software.atm_system.dto.response.TransactionHistoryResponse;
import java.util.List;

public interface iTransactionService {
    List<TransactionHistoryResponse> getRecentTransactions(String cardNumber);
}
