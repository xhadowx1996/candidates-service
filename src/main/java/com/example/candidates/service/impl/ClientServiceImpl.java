package com.example.candidates.service.impl;

import com.example.candidates.dto.*;
import com.example.candidates.entity.Client;
import com.example.candidates.exception.BusinessException;
import com.example.candidates.repository.ClientRepository;
import com.example.candidates.service.ClientService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.time.LocalDate;


import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ClientServiceImpl implements ClientService {

    private final ClientRepository repo;

    public ClientServiceImpl(ClientRepository repo) {
        this.repo = repo;
    }

    private int computeAge(LocalDate birthDate) {
        return Period.between(birthDate, LocalDate.now()).getYears();
    }

    private ClientResponse map(Client c) {
        return new ClientResponse(
                c.getId(),
                c.getFirstName(),
                c.getLastName(),
                c.getAge(),
                c.getBirthDate(),
                c.getBirthDate().plusYears(80)
        );
    }

    @Override
    public ClientResponse create(ClientRequest request) {
        int computedAge = computeAge(request.getBirthDate());
        if (Math.abs(computedAge - request.getAge()) > 1) {
            throw new BusinessException("Age does not match birthDate (tolerance ±1). Computed=" + computedAge);
        }
        Client c = new Client();
        c.setFirstName(request.getFirstName());
        c.setLastName(request.getLastName());
        c.setAge(request.getAge());
        c.setBirthDate(request.getBirthDate());
        repo.save(c);
        return map(c);
    }

    @Override
    public List<ClientResponse> findAll() {
        return repo.findAll().stream().map(this::map).collect(Collectors.toList());
    }

    @Override
    public ClientMetricsDto metrics() {
        List<Client> all = repo.findAll();
        int n = all.size();
        if (n == 0) return new ClientMetricsDto(0, 0, 0);
        double avg = all.stream().mapToInt(Client::getAge).average().orElse(0);
        double variance = all.stream()
                .mapToDouble(c -> Math.pow(c.getAge() - avg, 2))
                .sum() / n;
        double stddev = Math.sqrt(variance);
        return new ClientMetricsDto(n, avg, stddev);
    }

    @Override
    public ClientResponse getById(Long id) {
        Client c = repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Client not found"));
        return toResponse(c);
    }

    @Override
    public ClientResponse update(Long id, ClientRequest r) {
        Client c = repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Client not found"));

        c.setFirstName(r.getFirstName());
        c.setLastName(r.getLastName());
        c.setBirthDate(r.getBirthDate());
        c.setAge(r.getAge());

        Client saved = repo.save(c);
        return toResponse(saved);
    }

    @Override
    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Client not found");
        }
        repo.deleteById(id);
    }


    private ClientResponse toResponse(Client c) {
        LocalDate estimated = c.getBirthDate().plusYears(80);
        return new ClientResponse(
                c.getId(),
                c.getFirstName(),
                c.getLastName(),
                c.getAge(),
                c.getBirthDate(),
                estimated
        );
    }
}
