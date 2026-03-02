package com.fpt.software.atm_system.repository;

import com.fpt.software.atm_system.entity.Account;
import com.fpt.software.atm_system.entity.IDCard;
import com.fpt.software.atm_system.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface transactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findTop5ByIdCardAccountOrderByTransactionDateDesc(Account account);
}
