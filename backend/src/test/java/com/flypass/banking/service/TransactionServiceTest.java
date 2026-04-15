package com.flypass.banking.service;

import com.flypass.banking.dto.request.TransactionRequest;
import com.flypass.banking.entity.Account;
import com.flypass.banking.entity.AccountType;
import com.flypass.banking.entity.TransactionType;
import com.flypass.banking.exception.BusinessException;
import com.flypass.banking.repository.TransactionRepository;
import com.flypass.banking.service.impl.TransactionServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

class TransactionServiceTest {

    @Mock
    private TransactionRepository transactionRepository;

    @Mock
    private AccountService accountService;

    @InjectMocks
    private TransactionServiceImpl transactionService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void withdrawalShouldFailWhenSavingsGoesNegative() {
        Long accountId = 1L;
        Account account = Account.builder()
                .id(accountId)
                .type(AccountType.SAVINGS)
                .balance(BigDecimal.valueOf(100))
                .build();
        when(accountService.getAccount(accountId)).thenReturn(account);

        TransactionRequest request = new TransactionRequest(TransactionType.WITHDRAWAL, BigDecimal.valueOf(200));

        assertThatThrownBy(() -> transactionService.register(accountId, request))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining("saldo negativo");
    }
}
