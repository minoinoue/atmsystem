package com.fpt.software.atm_system.service.impl;

import com.fpt.software.atm_system.entity.Account;
import com.fpt.software.atm_system.entity.User;
import com.fpt.software.atm_system.repository.accountRepository;
import com.fpt.software.atm_system.service.iAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class AccountServiceImpl implements iAccountService {

    private final accountRepository accountRepo;

    @Autowired
    public AccountServiceImpl(accountRepository accountRepo) {
        this.accountRepo = accountRepo;
    }

    @Override
    public Account createAccount(User user) {
        Account account = new Account();
        account.setUser(user);
        account.setBalance(BigDecimal.ZERO);
        account.setCurrency("VND");
        return accountRepo.save(account);
    }
}
