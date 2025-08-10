package com.uchiwa.biblio_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.uchiwa.biblio_api.model.Genre;
import java.util.Optional;

public interface GenreRepository extends JpaRepository<Genre, Long> {
    Optional<Genre> findByName(String name);
}
