package com.fpt.software.atm_system.service;

import com.fpt.software.atm_system.dto.request.PinResetRequestDTO;
import com.fpt.software.atm_system.entity.Account;
import com.fpt.software.atm_system.entity.IDCard;

public interface iIDCardService {
    IDCard issueNewCard(Account account,String cardNumber, String rawPin);
    String generateRandomCardNumber();
    String generateRandomPin();
    IDCard findByCardNumber(String cardNumber);
    void resetPin(PinResetRequestDTO dto);
}
