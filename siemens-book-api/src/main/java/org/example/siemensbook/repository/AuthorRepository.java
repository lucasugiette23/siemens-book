package org.example.siemensbook.repository;

import org.example.siemensbook.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface AuthorRepository extends JpaRepository<Author, Long> {
    Optional<Author> findByUuid(UUID uuid);
    Optional<Author> findByNameIgnoreCase(String name);

}
