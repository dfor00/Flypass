package com.flypass.banking.controller;

import com.flypass.banking.dto.response.AccountResponse;
import com.flypass.banking.dto.request.TransactionRequest;
import com.flypass.banking.dto.response.TransactionResponse;
import com.flypass.banking.service.AccountService;
import com.flypass.banking.service.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;
    private final TransactionService transactionService;

    @GetMapping("/{accountId}")
    public ResponseEntity<AccountResponse> get(@PathVariable Long accountId) {
        return ResponseEntity.ok(accountService.findById(accountId));
    }

    @GetMapping("/{accountId}/balance")
    public ResponseEntity<BigDecimal> balance(@PathVariable Long accountId) {
        return ResponseEntity.ok(accountService.getBalance(accountId));
    }

    @GetMapping("/{accountId}/last-transactions")
    public ResponseEntity<List<TransactionResponse>> lastTransactions(@PathVariable Long accountId) {
        return ResponseEntity.ok(accountService.lastTransactions(accountId));
    }

    @GetMapping("/{accountId}/transactions")
    public ResponseEntity<List<TransactionResponse>> listTransactions(@PathVariable Long accountId) {
        return ResponseEntity.ok(transactionService.listByAccount(accountId));
    }

    @PostMapping("/{accountId}/transactions")
    public ResponseEntity<TransactionResponse> register(@PathVariable Long accountId, @Valid @RequestBody TransactionRequest request) {
        return ResponseEntity.ok(transactionService.register(accountId, request));
    }
}
