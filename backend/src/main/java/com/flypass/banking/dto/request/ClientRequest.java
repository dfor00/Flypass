package com.flypass.banking.dto.request;

import com.flypass.banking.entity.IdentificationType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;

import java.time.LocalDate;

public record ClientRequest(
        @NotBlank(message = "El nombre es obligatorio")
        String firstName,
        @NotBlank(message = "El apellido es obligatorio")
        String lastName,
        @NotNull(message = "El tipo de identificación es obligatorio")
        IdentificationType identificationType,
        @NotBlank(message = "El número de identificación es obligatorio")
        String identificationNumber,
        @Email(message = "Formato de correo inválido")
        @NotBlank(message = "El correo es obligatorio")
        String email,
        @NotNull(message = "La fecha de nacimiento es obligatoria")
        @Past(message = "La fecha de nacimiento debe estar en el pasado")
        LocalDate birthDate
) {
}
