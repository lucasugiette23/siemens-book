package org.example.siemensbook.service;

import lombok.RequiredArgsConstructor;
import org.example.siemensbook.dto.GenreRequest;
import org.example.siemensbook.dto.GenreResponse;
import org.example.siemensbook.exception.BusinessException;
import org.example.siemensbook.exception.NotFoundException;
import org.example.siemensbook.model.Genre;
import org.example.siemensbook.repository.GenreRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class GenreService {

    private final GenreRepository genreRepository;

    @Transactional
    public GenreResponse create(GenreRequest request) {
        genreRepository.findByNameIgnoreCase(request.getName())
                .ifPresent(g -> { throw new BusinessException("Genre already exists: " + g.getName()); });

        Genre genre = Genre.builder()
                .name(request.getName())
                .build();

        Genre saved = genreRepository.save(genre);
        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public GenreResponse getByUuid(UUID uuid) {
        Genre genre = genreRepository.findByUuid(uuid)
                .orElseThrow(() -> new NotFoundException("Genre not found: " + uuid));
        return toResponse(genre);
    }

    @Transactional(readOnly = true)
    public Page<GenreResponse> list(Pageable pageable) {
        return genreRepository.findAll(pageable).map(this::toResponse);
    }

    @Transactional
    public GenreResponse update(UUID uuid, GenreRequest request) {
        Genre genre = genreRepository.findByUuid(uuid)
                .orElseThrow(() -> new NotFoundException("Genre not found: " + uuid));

        if (request.getName() != null && !request.getName().isBlank()) {
            genreRepository.findByNameIgnoreCase(request.getName())
                    .filter(g -> !g.getUuid().equals(uuid))
                    .ifPresent(g -> { throw new BusinessException("Genre already exists: " + g.getName()); });

            genre.setName(request.getName());
        }

        return toResponse(genre);
    }

    @Transactional
    public void deleteByUuid(UUID uuid) {
        Genre genre = genreRepository.findByUuid(uuid)
                .orElseThrow(() -> new NotFoundException("Genre not found: " + uuid));

        if (genre.getBooks() != null && !genre.getBooks().isEmpty()) {
            throw new BusinessException("Cannot delete genre with existing books.");
        }

        genreRepository.delete(genre);
    }

    private GenreResponse toResponse(Genre g) {
        long booksCount = (g.getBooks() == null) ? 0L : g.getBooks().size();
        return new GenreResponse(g.getUuid(), g.getName(), booksCount);
    }
}
