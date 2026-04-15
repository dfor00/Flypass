package com.flypass.banking.mapper;

import com.flypass.banking.dto.request.AccountRequest;
import com.flypass.banking.dto.response.AccountResponse;
import com.flypass.banking.entity.Account;
import com.flypass.banking.entity.AccountStatus;
import com.flypass.banking.entity.Client;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class AccountMapper {

    public Account toEntity(AccountRequest request, Client client, String accountNumber, BigDecimal initialBalance) {
        return Account.builder()
                .accountNumber(accountNumber)
                .type(request.type())
                .status(AccountStatus.ACTIVE)
                .balance(initialBalance)
                .client(client)
                .build();
    }

    public AccountResponse toResponse(Account account) {
        return new AccountResponse(
                account.getId(),
                account.getAccountNumber(),
                account.getType(),
                account.getStatus(),
                account.getBalance()
        );
    }
}
