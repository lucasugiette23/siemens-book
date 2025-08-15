package org.example.siemensbook.repository;

import org.example.siemensbook.model.Genre;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface GenreRepository extends JpaRepository<Genre, Long> {

    Optional<Genre> findByUuid(UUID uuid);
    Optional<Genre> findByNameIgnoreCase(String name);
}
