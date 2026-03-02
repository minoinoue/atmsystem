package com.fpt.software.atm_system.service.impl;

import com.fpt.software.atm_system.dto.response.TransactionHistoryResponse;
import com.fpt.software.atm_system.entity.Account;
import com.fpt.software.atm_system.entity.IDCard;
import com.fpt.software.atm_system.entity.Transaction;
import com.fpt.software.atm_system.enums.TransactionType;
import com.fpt.software.atm_system.repository.accountRepository;
import com.fpt.software.atm_system.repository.iDCardRepository;
import com.fpt.software.atm_system.repository.transactionRepository;
import com.fpt.software.atm_system.service.iTransactionService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TransactionServiceImpl implements iTransactionService {
    private final transactionRepository transactionRepo;
    private final iDCardRepository cardRepo;

    @Autowired
    public TransactionServiceImpl(transactionRepository transactionRepo,  iDCardRepository cardRepo) {
        this.transactionRepo = transactionRepo;
        this.cardRepo = cardRepo;
    }

    @Override
    @Transactional
    public List<TransactionHistoryResponse> getRecentTransactions(String cardNumber) {
        IDCard card = cardRepo.findById(cardNumber)
                .orElseThrow(() -> new RuntimeException("Thẻ không tồn tại"));
        Account account = card.getAccount();

        List<Transaction> transactions = transactionRepo.findTop5ByIdCardAccountOrderByTransactionDateDesc(account);

        return transactions.stream().map(t -> {
            TransactionHistoryResponse dto = new TransactionHistoryResponse();
            dto.setDate(t.getTransactionDate());
            dto.setParticulars(t.getParticulars());

            if (t.getTransactionType() == TransactionType.WITHDRAW || t.getTransactionType() == TransactionType.DEPOSIT) {
                dto.setDebited(t.getAmount());
                dto.setCredited(BigDecimal.ZERO);
            } else {
                dto.setDebited(BigDecimal.ZERO);
                dto.setCredited(t.getAmount());
            }
            return dto;
        }).collect(Collectors.toList());
    }
}
