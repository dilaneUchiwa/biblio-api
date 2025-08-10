package com.uchiwa.biblio_api.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import com.uchiwa.biblio_api.repository.*;
import com.uchiwa.biblio_api.model.*;
import java.util.*;

@RestController
@RequestMapping("/api/genres")
public class GenreController {
    private final GenreRepository repo;

    public GenreController(GenreRepository repo) { this.repo = repo; }

    @PostMapping
    public ResponseEntity<Genre> create(@RequestBody Genre g) { return new ResponseEntity<>(repo.save(g), HttpStatus.CREATED); }

    @GetMapping
    public List<Genre> all() { return repo.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Genre> one(@PathVariable Long id) { return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }

    @PutMapping("/{id}")
    public Genre update(@PathVariable Long id, @RequestBody Genre payload) { return repo.findById(id).map(g -> { g.setName(payload.getName()); return repo.save(g); }).orElseThrow(); }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) { repo.deleteById(id); return ResponseEntity.noContent().build(); }
}
