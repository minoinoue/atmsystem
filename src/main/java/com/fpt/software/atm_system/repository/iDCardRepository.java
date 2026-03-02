package com.fpt.software.atm_system.repository;

import com.fpt.software.atm_system.entity.IDCard;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface iDCardRepository extends JpaRepository<IDCard, String> {
    Optional<IDCard> findByCardNumber(String cardNumber);
}
