package com.flypass.banking.service;

import com.flypass.banking.dto.request.TransactionRequest;
import com.flypass.banking.dto.response.TransactionResponse;

import java.util.List;

public interface TransactionService {

    TransactionResponse register(Long accountId, TransactionRequest request);

    List<TransactionResponse> listByAccount(Long accountId);
}
