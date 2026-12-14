package com.manufacturing.guardian.controller;

import com.manufacturing.guardian.model.ProductionLine;
import com.manufacturing.guardian.repository.ProductionLineRepository;
import com.manufacturing.guardian.service.RiskAssessmentService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:8501")
public class DisruptionController {
    private final ProductionLineRepository repository;
    private final RiskAssessmentService riskService;

    public DisruptionController(ProductionLineRepository repository, RiskAssessmentService riskService) {
        this.repository = repository;
        this.riskService = riskService;
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "UP", "application", "Manufacturing AI Guardian");
    }

    @GetMapping("/disruptions")
    public List<Map<String, Object>> all() {
        return repository.findAll().stream().map(riskService::assess).toList();
    }

    @GetMapping("/disruptions/{id}")
    public Map<String, Object> one(@PathVariable Long id) {
        ProductionLine line = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Production line not found"));
        return riskService.assess(line);
    }

    @PostMapping("/disruptions/{id}/escalate")
    public Map<String, Object> escalate(@PathVariable Long id) {
        ProductionLine line = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Production line not found"));
        line.setEscalated(true);
        return riskService.assess(repository.save(line));
    }
}
