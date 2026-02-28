package com.example.fdms.service;

import com.example.fdms.entity.Incident;
import com.example.fdms.repository.IncidentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IncidentService {

    private final IncidentRepository repository;

    public IncidentService(IncidentRepository repository) {
        this.repository = repository;
    }

    public Incident save(Incident incident) {
        return repository.save(incident);
    }

    public List<Incident> getAll() {
        return repository.findAll();
    }
}