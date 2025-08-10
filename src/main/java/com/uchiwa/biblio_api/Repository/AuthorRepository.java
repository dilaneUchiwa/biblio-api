package com.uchiwa.biblio_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.uchiwa.biblio_api.model.Author;
import java.util.Optional;

public interface AuthorRepository extends JpaRepository<Author, Long> {
    Optional<Author> findByName(String name);
}
