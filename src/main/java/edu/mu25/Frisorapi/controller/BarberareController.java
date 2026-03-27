package edu.mu25.Frisorapi.controller;

import edu.mu25.Frisorapi.entity.Barberare;
import edu.mu25.Frisorapi.repository.BarberareRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/barberare")
public class BarberareController {

    private final BarberareRepository repository;

    public BarberareController(BarberareRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Barberare create(@RequestBody Barberare barberare) {
        return repository.save(barberare);
    }

    @GetMapping
    public List<Barberare> getAll() {
        return repository.findAll();
    }
}