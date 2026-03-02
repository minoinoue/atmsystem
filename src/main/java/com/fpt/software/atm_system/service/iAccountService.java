package com.fpt.software.atm_system.service;

import com.fpt.software.atm_system.entity.Account;
import com.fpt.software.atm_system.entity.User;

import java.math.BigDecimal;

public interface iAccountService {
    Account createAccount(User user);
}
