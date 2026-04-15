package com.flypass.banking.service.impl;

import com.flypass.banking.dto.request.ClientRequest;
import com.flypass.banking.dto.response.ClientResponse;
import com.flypass.banking.entity.Client;
import com.flypass.banking.exception.BusinessException;
import com.flypass.banking.exception.ResourceNotFoundException;
import com.flypass.banking.mapper.ClientMapper;
import com.flypass.banking.repository.AccountRepository;
import com.flypass.banking.repository.ClientRepository;
import com.flypass.banking.service.ClientService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ClientServiceImpl implements ClientService {

    private static final int MIN_AGE = 18;

    private final ClientRepository clientRepository;
    private final AccountRepository accountRepository;
    private final ClientMapper clientMapper;

    @Override
    public List<ClientResponse> findAll() {
        return clientRepository.findAll().stream()
                .map(clientMapper::toResponse)
                .toList();
    }

    @Override
    public ClientResponse findById(Long id) {
        return clientMapper.toResponse(getClientEntity(id));
    }

    @Override
    public ClientResponse create(ClientRequest request) {
        validateAge(request.birthDate());
        ensureUniqueClient(request);

        Client client = clientMapper.toEntity(request);

        return clientMapper.toResponse(clientRepository.save(client));
    }

    @Override
    public ClientResponse update(Long id, ClientRequest request) {
        validateAge(request.birthDate());
        Client client = getClientEntity(id);
        ensureUniqueClientOnUpdate(client.getId(), request);

        clientMapper.updateEntity(client, request);

        return clientMapper.toResponse(clientRepository.save(client));
    }

    @Override
    public void delete(Long id) {
        Client client = getClientEntity(id);
        if (accountRepository.existsByClient(client)) {
            throw new BusinessException("No es posible eliminar clientes con cuentas activas");
        }
        clientRepository.delete(client);
    }

    @Override
    public Client getClientEntity(Long id) {
        return clientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado"));
    }

    private void ensureUniqueClient(ClientRequest request) {
        if (clientRepository.existsByIdentificationNumber(request.identificationNumber())) {
            throw new BusinessException("Ya existe un cliente con este número de identificación");
        }
        if (clientRepository.existsByEmail(request.email())) {
            throw new BusinessException("Ya existe un cliente con este correo");
        }
    }

    private void ensureUniqueClientOnUpdate(Long clientId, ClientRequest request) {
        if (clientRepository.existsByIdentificationNumberAndIdNot(request.identificationNumber(), clientId)) {
            throw new BusinessException("Ya existe un cliente con este número de identificación");
        }
        if (clientRepository.existsByEmailAndIdNot(request.email(), clientId)) {
            throw new BusinessException("Ya existe un cliente con este correo");
        }
    }

    private void validateAge(LocalDate birthDate) {
        int age = Period.between(birthDate, LocalDate.now()).getYears();
        if (age < MIN_AGE) {
            throw new BusinessException("No se permiten menores de edad");
        }
    }

    private ClientResponse toResponse(Client client) {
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
