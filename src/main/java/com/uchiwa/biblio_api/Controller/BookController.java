package com.uchiwa.biblio_api.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import com.uchiwa.biblio_api.service.*;
import com.uchiwa.biblio_api.model.*;
import java.util.*;

@RestController
@RequestMapping("/api/books")
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public ResponseEntity<Book> create(@RequestBody BookCreateRequest req) {
        Book b = Book.builder().title(req.title).isbn(req.isbn).publishedAt(req.publishedAt).totalCopies(req.totalCopies).availableCopies(req.availableCopies).build();
        return new ResponseEntity<>(bookService.create(b, new HashSet<>(req.authors), req.genre), HttpStatus.CREATED);
    }

    @GetMapping
    public List<Book> all() { return bookService.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Book> one(@PathVariable Long id) { return bookService.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build()); }

    @PutMapping("/{id}")
    public Book update(@PathVariable Long id, @RequestBody Book payload) { return bookService.update(id, payload); }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) { bookService.delete(id); return ResponseEntity.noContent().build(); }

    public static class BookCreateRequest {
        public String title;
        public String isbn;
        public java.time.LocalDate publishedAt;
        public Integer totalCopies;
        public Integer availableCopies;
        public List<String> authors;
        public String genre;
    }
}
