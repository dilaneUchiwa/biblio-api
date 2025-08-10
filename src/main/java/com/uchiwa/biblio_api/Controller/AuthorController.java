package com.uchiwa.biblio_api.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import com.uchiwa.biblio_api.repository.*;
import com.uchiwa.biblio_api.model.*;
import java.util.*;

@RestController
@RequestMapping("/api/authors")
public class AuthorController {
    private final AuthorRepository repo;

    public AuthorController(AuthorRepository repo) { this.repo = repo; }

    @PostMapping
    public ResponseEntity<Author> create(@RequestBody Author a) { return new ResponseEntity<>(repo.save(a), HttpStatus.CREATED); }

    @GetMapping
    public List<Author> all() { return repo.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Author> one(@PathVariable Long id) { return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }

    @PutMapping("/{id}")
    public Author update(@PathVariable Long id, @RequestBody Author payload) { return repo.findById(id).map(a -> { a.setName(payload.getName()); a.setBio(payload.getBio()); return repo.save(a); }).orElseThrow(); }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) { repo.deleteById(id); return ResponseEntity.noContent().build(); }
}
