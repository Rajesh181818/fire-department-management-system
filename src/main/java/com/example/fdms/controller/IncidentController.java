package com.example.fdms.controller;

import com.example.fdms.entity.Incident;
import com.example.fdms.service.IncidentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/incidents")
public class IncidentController {

    private final IncidentService service;

    public IncidentController(IncidentService service) {
        this.service = service;
    }

    @PostMapping
    public Incident create(@RequestBody Incident incident) {
        return service.save(incident);
    }

    @GetMapping
    public List<Incident> getAll() {
        return service.getAll();
    }
}