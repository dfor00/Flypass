package com.flypass.banking.service;

import com.flypass.banking.dto.request.AccountRequest;
import com.flypass.banking.entity.AccountType;
import com.flypass.banking.entity.Client;
import com.flypass.banking.exception.BusinessException;
import com.flypass.banking.repository.AccountRepository;
import com.flypass.banking.repository.TransactionRepository;
import com.flypass.banking.service.generator.AccountNumberGenerator;
import com.flypass.banking.service.impl.AccountServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.when;

class AccountServiceTest {

    @Mock
    private AccountRepository accountRepository;

    @Mock
    private TransactionRepository transactionRepository;

    @Mock
    private ClientService clientService;

    @Mock
    private AccountNumberGenerator accountNumberGenerator;

    @InjectMocks
    private AccountServiceImpl accountService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void createSavingsAccountShouldRejectNegativeInitialBalance() {
        Long clientId = 1L;
        Client client = Client.builder().id(clientId).build();
        when(clientService.getClientEntity(clientId)).thenReturn(client);

        AccountRequest request = new AccountRequest(AccountType.SAVINGS, BigDecimal.valueOf(-10));

        assertThatThrownBy(() -> accountService.create(clientId, request))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining("saldo inicial");
    }
}
