package org.example.siemensbook.model;

import jakarta.persistence.*;
import lombok.*;


import java.util.UUID;

@Entity
@Table(name = "books")
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    ///Using UUID for more security
    @Column(nullable = false, unique = true, updatable = false)
    private UUID uuid;
    private String title;
    @ManyToOne
    @JoinColumn(name = "author_id")
    private Author author;
    @ManyToOne
    @JoinColumn(name = "genre_id")
    private Genre genre;

    @PrePersist
    private void ensureUuid() {
        if (uuid == null) uuid = UUID.randomUUID();
    }
}
