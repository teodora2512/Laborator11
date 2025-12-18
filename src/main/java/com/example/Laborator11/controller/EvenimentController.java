package com.example.Laborator11.controller;

import com.example.Laborator11.entity.Eveniment;
import com.example.Laborator11.repository.EvenimentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/jpa/evenimente")
public class EvenimentController {

    @Autowired
    private EvenimentRepository repo;

    @GetMapping
    public List<Eveniment> getAll() {
        return repo.findAll();
    }

    @GetMapping("/locatie/{locatie}")
    public List<Eveniment> getByLocatie(@PathVariable String locatie) {
        return repo.findByLocatie(locatie);
    }

    @GetMapping("/data/{data}")
    public List<Eveniment> getByData(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate data) {
        return repo.findByDataEveniment(data);
    }

    @PostMapping
    public ResponseEntity<Eveniment> create(@RequestBody Eveniment ev) {
        Eveniment saved = repo.save(ev);
        return ResponseEntity.created(URI.create("/jpa/evenimente/" + saved.getId())).body(saved);
    }

    @PutMapping
    public ResponseEntity<Eveniment> update(@RequestBody Eveniment ev) {
        if (ev.getId() == null || !repo.existsById(ev.getId())) {
            return ResponseEntity.notFound().build();
        }
        Eveniment saved = repo.save(ev);
        return ResponseEntity.ok(saved);
    }

    @DeleteMapping("/id/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repo.existsById(id)) return ResponseEntity.notFound().build();
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
