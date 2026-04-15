package com.flypass.banking.repository;

import com.flypass.banking.entity.Account;
import com.flypass.banking.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Long> {

    boolean existsByAccountNumber(String accountNumber);

    List<Account> findByClient(Client client);

    boolean existsByClient(Client client);

    Optional<Account> findByAccountNumber(String accountNumber);
}
