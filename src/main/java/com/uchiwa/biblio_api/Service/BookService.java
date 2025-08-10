package com.uchiwa.biblio_api.service;

import com.uchiwa.biblio_api.model.*;
import com.uchiwa.biblio_api.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.*;

@Service
@Transactional
public class BookService {
    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final GenreRepository genreRepository;

    public BookService(BookRepository bookRepository, AuthorRepository authorRepository, GenreRepository genreRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
        this.genreRepository = genreRepository;
    }

    public Book create(Book b, Set<String> authorNames, String genreName) {
        Set<Author> authors = new HashSet<>();
        for (String name : authorNames) {
            Author a = authorRepository.findByName(name).orElseGet(() -> authorRepository.save(Author.builder().name(name).build()));
            authors.add(a);
        }
        Genre g = genreRepository.findByName(genreName).orElseGet(() -> genreRepository.save(Genre.builder().name(genreName).build()));
        b.setAuthors(authors);
        b.setGenre(g);
        if (b.getAvailableCopies() == null) b.setAvailableCopies(b.getTotalCopies());
        return bookRepository.save(b);
    }

    public Optional<Book> findById(Long id) { return bookRepository.findById(id); }

    public List<Book> findAll() { return bookRepository.findAll(); }

    public Book update(Long id, Book payload) {
        return bookRepository.findById(id).map(b -> {
            b.setTitle(payload.getTitle());
            b.setIsbn(payload.getIsbn());
            b.setPublishedAt(payload.getPublishedAt());
            b.setTotalCopies(payload.getTotalCopies());
            b.setAvailableCopies(payload.getAvailableCopies());
            return bookRepository.save(b);
        }).orElseThrow();
    }

    public void delete(Long id) { bookRepository.deleteById(id); }
}
