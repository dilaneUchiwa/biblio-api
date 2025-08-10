package com.uchiwa.biblio_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.uchiwa.biblio_api.model.Role;
import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(String name);
}
