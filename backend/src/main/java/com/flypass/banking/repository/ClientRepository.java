package com.flypass.banking.repository;

import com.flypass.banking.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {

    boolean existsByIdentificationNumber(String identificationNumber);

    boolean existsByEmail(String email);

    boolean existsByIdentificationNumberAndIdNot(String identificationNumber, Long id);

    boolean existsByEmailAndIdNot(String email, Long id);
}
