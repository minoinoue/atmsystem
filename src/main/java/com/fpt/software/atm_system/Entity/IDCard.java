package com.fpt.software.atm_system.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.List;

@Entity
@Table(name = "idcards")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class IDCard {
    @Id
    private String cardNumber;
    private String pin;
    private int failedAttempts = 0;

    @ManyToOne
    @JoinColumn(name = "account_id")
    private Account account;

    @OneToMany(mappedBy = "idCard", cascade = CascadeType.ALL)
    private List<Transaction> transactions;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
