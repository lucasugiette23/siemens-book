package org.example.siemensbook.repository;

import org.example.siemensbook.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface BookRepository extends JpaRepository<Book, Long> {

   Optional<Book> findByUuid(UUID uuid);
}
