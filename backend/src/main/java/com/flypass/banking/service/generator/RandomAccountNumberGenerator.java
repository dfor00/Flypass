package com.flypass.banking.service.generator;

import com.flypass.banking.entity.AccountType;
import com.flypass.banking.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.security.SecureRandom;

@Component
@RequiredArgsConstructor
public class RandomAccountNumberGenerator implements AccountNumberGenerator {

    private static final int ACCOUNT_LENGTH = 10;

    private final AccountRepository accountRepository;
    private final SecureRandom secureRandom = new SecureRandom();

    @Override
    public String generate(AccountType type) {
        String accountNumber;
        do {
            StringBuilder builder = new StringBuilder(type.getPrefix());
            while (builder.length() < ACCOUNT_LENGTH) {
                builder.append(secureRandom.nextInt(10));
            }
            accountNumber = builder.toString();
        } while (accountRepository.existsByAccountNumber(accountNumber));
        return accountNumber;
    }
}
