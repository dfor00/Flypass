package com.flypass.banking.dto.response;

import com.flypass.banking.entity.AccountStatus;
import com.flypass.banking.entity.AccountType;

import java.math.BigDecimal;

public record AccountResponse(
        Long id,
        String accountNumber,
        AccountType type,
        AccountStatus status,
        BigDecimal balance
) {
}
