package com.fpt.software.atm_system.repository;

import com.fpt.software.atm_system.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface accountRepository extends JpaRepository<Account, Long> {
}
