package org.example.siemensbook.service;


import lombok.RequiredArgsConstructor;
import org.example.siemensbook.dto.AuthorRequest;
import org.example.siemensbook.dto.AuthorResponse;
import org.example.siemensbook.exception.BusinessException;
import org.example.siemensbook.exception.NotFoundException;
import org.example.siemensbook.mapper.AuthorMapper;
import org.example.siemensbook.model.Author;
import org.example.siemensbook.repository.AuthorRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

import static org.example.siemensbook.mapper.AuthorMapper.toResponse;

@Service
@RequiredArgsConstructor
public class AuthorService {

    private final AuthorRepository authorRepository;
    private final AuthorMapper authorMapper;

    @Transactional
    public AuthorResponse create(AuthorRequest request) {
        authorRepository.findByNameIgnoreCase(request.getName())
                .ifPresent(a -> { throw new BusinessException("Author already exists: " + a.getName()); });

        Author author = Author.builder()
                .name(request.getName())
                .build();

        Author saved = authorRepository.save(author);
        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public AuthorResponse getByUuid(UUID uuid) {
        Author author = authorRepository.findByUuid(uuid)
                .orElseThrow(() -> new NotFoundException("Author not found: " + uuid));
        return toResponse(author);
    }

    @Transactional(readOnly = true)
    public Page<AuthorResponse> list(Pageable pageable) {
        return authorRepository.findAll(pageable)
                .map(authorMapper::toResponseNotStatic);
    }

    @Transactional
    public AuthorResponse update(UUID uuid, AuthorRequest request) {
        Author author = authorRepository.findByUuid(uuid)
                .orElseThrow(() -> new NotFoundException("Author not found: " + uuid));

        if (request.getName() != null && !request.getName().isBlank()) {
            authorRepository.findByNameIgnoreCase(request.getName())
                    .filter(a -> !a.getUuid().equals(uuid))
                    .ifPresent(a -> { throw new BusinessException("Author already exists: " + a.getName()); });

            author.setName(request.getName());
        }

        // / dirty checking
        return toResponse(author);
    }

    @Transactional
    public void deleteByUuid(UUID uuid) {
        Author author = authorRepository.findByUuid(uuid)
                .orElseThrow(() -> new NotFoundException("Author not found: " + uuid));

        if (author.getBooks() != null && !author.getBooks().isEmpty()) {
            throw new BusinessException("Cannot delete author with existing books.");
        }

        authorRepository.delete(author);
    }
}