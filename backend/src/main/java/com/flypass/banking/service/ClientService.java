package com.flypass.banking.service;

import com.flypass.banking.dto.request.ClientRequest;
import com.flypass.banking.dto.response.ClientResponse;
import com.flypass.banking.entity.Client;

import java.util.List;

public interface ClientService {

    List<ClientResponse> findAll();

    ClientResponse findById(Long id);

    ClientResponse create(ClientRequest request);

    ClientResponse update(Long id, ClientRequest request);

    void delete(Long id);

    Client getClientEntity(Long id);
}
