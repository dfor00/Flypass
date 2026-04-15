package com.flypass.banking.mapper;

import com.flypass.banking.dto.request.ClientRequest;
import com.flypass.banking.dto.response.ClientResponse;
import com.flypass.banking.entity.Client;
import org.springframework.stereotype.Component;

@Component
public class ClientMapper {

    public Client toEntity(ClientRequest request) {
        return Client.builder()
                .firstName(request.firstName())
                .lastName(request.lastName())
                .identificationType(request.identificationType())
                .identificationNumber(request.identificationNumber())
                .email(request.email())
                .birthDate(request.birthDate())
                .build();
    }

    public void updateEntity(Client client, ClientRequest request) {
        client.setFirstName(request.firstName());
        client.setLastName(request.lastName());
        client.setIdentificationType(request.identificationType());
        client.setIdentificationNumber(request.identificationNumber());
        client.setEmail(request.email());
        client.setBirthDate(request.birthDate());
    }

    public ClientResponse toResponse(Client client) {
        return new ClientResponse(
                client.getId(),
                client.getFirstName(),
                client.getLastName(),
                client.getIdentificationType(),
                client.getIdentificationNumber(),
                client.getEmail(),
                client.getBirthDate(),
                client.getCreatedAt(),
                client.getUpdatedAt()
        );
    }
}
