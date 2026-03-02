package com.fpt.software.atm_system.security;

import com.fpt.software.atm_system.entity.IDCard;
import com.fpt.software.atm_system.repository.iDCardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CardUserDetailsService implements UserDetailsService {
    private final iDCardRepository cardRepo;

    @Autowired
    public CardUserDetailsService(iDCardRepository cardRepo){
        this.cardRepo = cardRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String cardNumber) throws UsernameNotFoundException {
        IDCard card = cardRepo.findById(cardNumber)
                .orElseThrow(() -> new UsernameNotFoundException("Card not found"));

        // Kiểm tra logic thẻ bị khóa nếu cần
        return User.builder()
                .username(card.getCardNumber())
                .password(card.getPin())
                .authorities("ROLE_USER")
                .build();
    }
}
