package com.fpt.software.atm_system.service.impl;

import com.fpt.software.atm_system.entity.Account;
import com.fpt.software.atm_system.entity.IDCard;
import com.fpt.software.atm_system.entity.Transaction;
import com.fpt.software.atm_system.repository.accountRepository;
import com.fpt.software.atm_system.repository.iDCardRepository;
import com.fpt.software.atm_system.repository.transactionRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class) // Sử dụng Mockito để giả lập dependencies
class TransactionServiceImplTest {

    @Mock
    private iDCardRepository cardRepo;
    @Mock
    private accountRepository accountRepo;
    @Mock
    private transactionRepository txRepo;

    @InjectMocks
    private TransactionServiceImpl transactionService;

    private IDCard mockCard;
    private Account mockAccount;

    @BeforeEach
    void setUp() {
        mockAccount = new Account();
        mockAccount.setBalance(new BigDecimal("1000.00"));

        mockCard = new IDCard();
        mockCard.setCardNumber("123456");
        mockCard.setAccount(mockAccount);
    }

    @Test
    void withdraw_Success_ShouldDecreaseBalance() {
        // GIVEN: Giả lập khi tìm thẻ "123456" sẽ trả về mockCard
        when(cardRepo.findById("123456")).thenReturn(Optional.of(mockCard));

        // WHEN: Thực hiện rút 500
        transactionService.withdraw("123456", new BigDecimal("500.00"));

        // THEN: Kiểm tra số dư còn lại là 500
        assertEquals(new BigDecimal("500.00"), mockAccount.getBalance());
        verify(accountRepo, times(1)).save(mockAccount); // Đảm bảo hàm save được gọi
        verify(txRepo, times(1)).save(any(Transaction.class)); // Đảm bảo có lưu log
    }

    @Test
    void withdraw_InsufficientBalance_ShouldThrowException() {
        // GIVEN
        when(cardRepo.findById("123456")).thenReturn(Optional.of(mockCard));

        // WHEN & THEN: Rút 2000 trong khi chỉ có 1000 -> Phải bắn lỗi
        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            transactionService.withdraw("123456", new BigDecimal("2000.00"));
        });

        assertEquals("Invalid Balance", exception.getMessage());
        verify(accountRepo, never()).save(any()); // Đảm bảo KHÔNG lưu dữ liệu nếu lỗi
    }
}