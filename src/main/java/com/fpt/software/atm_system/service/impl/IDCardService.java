package com.fpt.software.atm_system.service.impl;

import com.fpt.software.atm_system.dto.request.PinResetRequestDTO;
import com.fpt.software.atm_system.entity.Account;
import com.fpt.software.atm_system.entity.IDCard;
import com.fpt.software.atm_system.repository.iDCardRepository;
import com.fpt.software.atm_system.service.iIDCardService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class IDCardService implements iIDCardService {
    private final iDCardRepository cardRepo;
    private final PasswordEncoder passwordEncoder;

    @Override
    public IDCard issueNewCard(Account account,String cardNumber, String rawPin) {

        if (cardRepo.existsById(cardNumber)) {
            throw new RuntimeException("Số thẻ " + cardNumber + " đã tồn tại trong hệ thống!");
        }

        if (rawPin == null || !rawPin.matches("\\d{4}")) {
            throw new RuntimeException("Mã PIN phải là chuỗi từ 4 chữ số!");
        }

        IDCard card = new IDCard();
        card.setCardNumber(generateRandomCardNumber());
        card.setPin(passwordEncoder.encode(rawPin));
        card.setAccount(account);
        card.setUser(account.getUser());
        return cardRepo.save(card);
    }

    @Override
    public String generateRandomCardNumber() {
        return String.format("%016d", new java.util.Random().nextLong() & Long.MAX_VALUE).substring(0, 16);
    }

    @Override
    public String generateRandomPin() {
        return String.format("%04d", new java.util.Random().nextInt(10000));
    }

    @Autowired
    public IDCardService(iDCardRepository cardRepo, PasswordEncoder passwordEncoder) {
        this.cardRepo = cardRepo;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public IDCard findByCardNumber(String cardNumber) {
        return cardRepo.findById(cardNumber)
                .orElseThrow(() -> new RuntimeException("Card not found"));
    }

    @Override
    @Transactional
    public void resetPin(PinResetRequestDTO dto) {
        IDCard card = cardRepo.findById(dto.getCardNumber())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy số thẻ: " + dto.getCardNumber()));

        if (!passwordEncoder.matches(dto.getOldPin(), card.getPin())) {
            throw new RuntimeException("Mã PIN cũ không chính xác!");
        }

        if (!dto.getNewPin().equals(dto.getConfirmNewPin())) {
            throw new RuntimeException("Mã PIN mới và xác nhận không khớp!");
        }

        if (!dto.getNewPin().matches("\\d{4}")) {
            throw new RuntimeException("Mã PIN phải có 4 chữ số!");
        }

        card.setPin(passwordEncoder.encode(dto.getNewPin()));
        cardRepo.save(card);
    }
}
