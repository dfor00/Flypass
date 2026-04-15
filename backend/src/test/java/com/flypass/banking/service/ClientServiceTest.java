package com.flypass.banking.service;

import com.flypass.banking.dto.request.ClientRequest;
import com.flypass.banking.entity.IdentificationType;
import com.flypass.banking.exception.BusinessException;
import com.flypass.banking.repository.AccountRepository;
import com.flypass.banking.repository.ClientRepository;
import com.flypass.banking.service.impl.ClientServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ClientServiceTest {

    @Mock
    private ClientRepository clientRepository;

    @Mock
    private AccountRepository accountRepository;

    @InjectMocks
    private ClientServiceImpl clientService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void createShouldRejectUnderageClient() {
        ClientRequest request = new ClientRequest(
                "Juan",
                "Pérez",
                IdentificationType.CC,
                "10101010",
                "juan@example.com",
                LocalDate.now().minusYears(17)
        );

        assertThatThrownBy(() -> clientService.create(request))
                .isInstanceOf(BusinessException.class)
                .hasMessageContaining("No se permiten menores de edad");
    }
}
