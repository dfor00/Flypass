package com.flypass.banking.service.impl;

import com.flypass.banking.dto.request.TransactionRequest;
import com.flypass.banking.dto.response.TransactionResponse;
import com.flypass.banking.entity.Account;
import com.flypass.banking.entity.AccountType;
import com.flypass.banking.entity.Transaction;
import com.flypass.banking.exception.BusinessException;
import com.flypass.banking.mapper.TransactionMapper;
import com.flypass.banking.repository.TransactionRepository;
import com.flypass.banking.service.AccountService;
import com.flypass.banking.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final AccountService accountService;
    private final TransactionMapper transactionMapper;

    @Override
    public TransactionResponse register(Long accountId, TransactionRequest request) {
        Account account = accountService.getAccount(accountId);

        BigDecimal newBalance = switch (request.type()) {
            case DEPOSIT -> account.getBalance().add(request.amount());
            case WITHDRAWAL -> handleWithdrawal(account, request.amount());
        };

        account.setBalance(newBalance);

        Transaction transaction = Transaction.builder()
                .account(account)
                .type(request.type())
                .amount(request.amount())
                .balanceAfter(newBalance)
                .build();

        return transactionMapper.toResponse(transactionRepository.save(transaction));
    }

    @Override
    public List<TransactionResponse> listByAccount(Long accountId) {
        Account account = accountService.getAccount(accountId);
        return transactionRepository.findByAccountOrderByCreatedAtDesc(account).stream()
                .map(transactionMapper::toResponse)
                .toList();
    }

    private BigDecimal handleWithdrawal(Account account, BigDecimal amount) {
        BigDecimal newBalance = account.getBalance().subtract(amount);
        if (account.getType() == AccountType.SAVINGS && newBalance.compareTo(BigDecimal.ZERO) < 0) {
            throw new BusinessException("Las cuentas de ahorro no pueden quedar con saldo negativo");
        }
        return newBalance;
    }

}
