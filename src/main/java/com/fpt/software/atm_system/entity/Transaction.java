package com.fpt.software.atm_system.entity;

import com.fpt.software.atm_system.enums.TransactionType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    private TransactionType transactionType;

    private LocalDateTime transactionDate = LocalDateTime.now();
    private String particulars;
    private String targetCardNumber;
    private BigDecimal balanceAfter;
    private BigDecimal balanceBefore;

    @ManyToOne
    @JoinColumn(name = "card_number")
    private IDCard idCard;
}
