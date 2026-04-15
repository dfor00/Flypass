package com.flypass.banking.repository;

import com.flypass.banking.entity.Account;
import com.flypass.banking.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findTop5ByAccountOrderByCreatedAtDesc(Account account);

    List<Transaction> findByAccountOrderByCreatedAtDesc(Account account);
}
