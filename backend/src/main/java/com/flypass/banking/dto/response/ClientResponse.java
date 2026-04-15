package com.flypass.banking.dto.response;

import com.flypass.banking.entity.IdentificationType;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record ClientResponse(
        Long id,
        String firstName,
        String lastName,
        IdentificationType identificationType,
        String identificationNumber,
        String email,
        LocalDate birthDate,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
