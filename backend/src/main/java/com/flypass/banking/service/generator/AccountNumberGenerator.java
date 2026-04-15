package com.flypass.banking.service.generator;

import com.flypass.banking.entity.AccountType;

public interface AccountNumberGenerator {
    String generate(AccountType type);
}
