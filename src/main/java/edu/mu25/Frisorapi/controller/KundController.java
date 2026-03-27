package edu.mu25.Frisorapi.controller;

import edu.mu25.Frisorapi.entity.Kund;
import edu.mu25.Frisorapi.repository.KundRepository;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/kunder")
public class KundController {

    private final KundRepository repository;

    public KundController(KundRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Kund create(@RequestBody Kund kund) {
        return repository.save(kund);
    }

    @GetMapping
    public List<Kund> getAll() {
        return repository.findAll();
    }
}