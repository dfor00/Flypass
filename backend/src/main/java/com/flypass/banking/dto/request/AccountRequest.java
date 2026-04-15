package com.flypass.banking.dto.request;

import com.flypass.banking.entity.AccountType;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record AccountRequest(
        @NotNull(message = "El tipo de cuenta es obligatorio")
        AccountType type,
        BigDecimal initialBalance
) {
}
