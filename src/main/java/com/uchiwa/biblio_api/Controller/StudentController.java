package com.uchiwa.biblio_api.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import com.uchiwa.biblio_api.repository.*;
import com.uchiwa.biblio_api.model.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final StudentRepository repo;

    public StudentController(StudentRepository repo) { this.repo = repo; }

    @PostMapping
    public ResponseEntity<Student> create(@RequestBody Student s) { return new ResponseEntity<>(repo.save(s), HttpStatus.CREATED); }

    @GetMapping
    public List<Student> all() { return repo.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Student> one(@PathVariable Long id) { return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }

    @PutMapping("/{id}")
    public Student update(@PathVariable Long id, @RequestBody Student payload) { return repo.findById(id).map(s -> { s.setFirstName(payload.getFirstName()); s.setLastName(payload.getLastName()); s.setEmail(payload.getEmail()); return repo.save(s); }).orElseThrow(); }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) { repo.deleteById(id); return ResponseEntity.noContent().build(); }
}
