package com.uchiwa.biblio_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.uchiwa.biblio_api.model.Book;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {
    Optional<Book> findByIsbn(String isbn);
}
