package com.flypass.banking.service.impl;

import com.flypass.banking.dto.request.AccountRequest;
import com.flypass.banking.dto.response.AccountResponse;
import com.flypass.banking.dto.response.TransactionResponse;
import com.flypass.banking.entity.*;
import com.flypass.banking.exception.BusinessException;
import com.flypass.banking.exception.ResourceNotFoundException;
import com.flypass.banking.mapper.AccountMapper;
import com.flypass.banking.mapper.TransactionMapper;
import com.flypass.banking.repository.AccountRepository;
import com.flypass.banking.repository.TransactionRepository;
import com.flypass.banking.service.AccountService;
import com.flypass.banking.service.ClientService;
import com.flypass.banking.service.generator.AccountNumberGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private final TransactionRepository transactionRepository;
    private final ClientService clientService;
    private final AccountNumberGenerator accountNumberGenerator;
    private final AccountMapper accountMapper;
    private final TransactionMapper transactionMapper;

    @Override
    public AccountResponse create(Long clientId, AccountRequest request) {
        Client client = clientService.getClientEntity(clientId);
        BigDecimal initialBalance = request.initialBalance() != null ? request.initialBalance() : BigDecimal.ZERO;
        validateInitialBalance(request.type(), initialBalance);

        String accountNumber = accountNumberGenerator.generate(request.type());
        Account account = accountMapper.toEntity(request, client, accountNumber, initialBalance);

        return accountMapper.toResponse(accountRepository.save(account));
    }

    @Override
    public List<AccountResponse> findByClient(Long clientId) {
        Client client = clientService.getClientEntity(clientId);
        return accountRepository.findByClient(client).stream()
                .map(accountMapper::toResponse)
                .toList();
    }

    @Override
    public AccountResponse findByAccountNumber(String accountNumber) {
        return accountMapper.toResponse(accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Cuenta no encontrada")));
    }

    @Override
    public AccountResponse findById(Long accountId) {
        return accountMapper.toResponse(getAccount(accountId));
    }

    @Override
    public BigDecimal getBalance(Long accountId) {
        return getAccount(accountId).getBalance();
    }

    @Override
    public List<TransactionResponse> lastTransactions(Long accountId) {
        Account account = getAccount(accountId);
        return transactionRepository.findTop5ByAccountOrderByCreatedAtDesc(account).stream()
                .map(transactionMapper::toResponse)
                .toList();
    }

    @Override
    public Account getAccount(Long id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cuenta no encontrada"));
    }

    private void validateInitialBalance(AccountType type, BigDecimal initialBalance) {
        if (type == AccountType.SAVINGS && initialBalance.compareTo(BigDecimal.ZERO) < 0) {
            throw new BusinessException("El saldo inicial de una cuenta de ahorro debe ser mayor o igual a 0");
        }
    }

}
