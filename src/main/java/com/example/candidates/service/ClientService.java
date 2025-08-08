package com.example.candidates.service;

import com.example.candidates.dto.*;
import java.util.List;

public interface ClientService {
    ClientResponse create(ClientRequest request);
    List<ClientResponse> findAll();
    ClientMetricsDto metrics();
    ClientResponse getById(Long id);
    ClientResponse update(Long id, ClientRequest request);
    void delete(Long id);
}
