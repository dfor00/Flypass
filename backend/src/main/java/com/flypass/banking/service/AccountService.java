package com.flypass.banking.service;

import com.flypass.banking.dto.request.AccountRequest;
import com.flypass.banking.dto.response.AccountResponse;
import com.flypass.banking.dto.response.TransactionResponse;
import com.flypass.banking.entity.Account;

import java.math.BigDecimal;
import java.util.List;

public interface AccountService {

    AccountResponse create(Long clientId, AccountRequest request);

    List<AccountResponse> findByClient(Long clientId);

    AccountResponse findByAccountNumber(String accountNumber);

    AccountResponse findById(Long accountId);

    BigDecimal getBalance(Long accountId);

    List<TransactionResponse> lastTransactions(Long accountId);

    Account getAccount(Long id);
}
