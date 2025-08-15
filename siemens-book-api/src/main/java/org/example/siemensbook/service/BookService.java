package org.example.siemensbook.service;

import lombok.RequiredArgsConstructor;
import org.example.siemensbook.dto.BookRequest;
import org.example.siemensbook.dto.BookResponse;
import org.example.siemensbook.exception.BusinessException;
import org.example.siemensbook.exception.NotFoundException;
import org.example.siemensbook.mapper.BookMapper;
import org.example.siemensbook.model.Author;
import org.example.siemensbook.model.Book;
import org.example.siemensbook.model.Genre;
import org.example.siemensbook.repository.AuthorRepository;
import org.example.siemensbook.repository.BookRepository;
import org.example.siemensbook.repository.GenreRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BookService {

    private final AuthorRepository authorRepository;
    private final GenreRepository genreRepository;
    private final BookRepository bookRepository;

    @Transactional
    public BookResponse createBook(BookRequest request) {
        Author author = authorRepository.findByUuid(request.getAuthorUuid())
                .orElseThrow(() -> new NotFoundException("Author not found"));

        Genre genre = genreRepository.findByUuid(request.getGenreUuid())
                .orElseThrow(() -> new NotFoundException("Genre not found"));

        Book book = Book.builder()
                .title(request.getTitle())
                .author(author)
                .genre(genre)
                .build();

        return BookMapper.toResponse(bookRepository.save(book));
    }

    @Transactional(readOnly = true)
    public BookResponse getBookByUuid(UUID uuid) {
        Book book = bookRepository.findByUuid(uuid)
                .orElseThrow(() -> new NotFoundException("Book not found: " + uuid));
        return BookMapper.toResponse(book);
    }

    //adding @Transactional to guarantee the transaction and use dirty checking
    @Transactional
    public BookResponse updateBook(BookRequest request) {
        if (request.getUuid() == null) {
            throw new BusinessException("UUID is required for update");
        }

        Book book = bookRepository.findByUuid(request.getUuid())
                .orElseThrow(() -> new NotFoundException("Book not found: " + request.getUuid()));

        if (request.getTitle() != null && !request.getTitle().isBlank()) {
            book.setTitle(request.getTitle());
        }

        if (request.getAuthorUuid() != null) {
            Author author = authorRepository.findByUuid(request.getAuthorUuid())
                    .orElseThrow(() -> new NotFoundException("Author not found"));
            book.setAuthor(author);
        }

        if (request.getGenreUuid() != null) {
            Genre genre = genreRepository.findByUuid(request.getGenreUuid())
                    .orElseThrow(() -> new NotFoundException("Genre not found"));
            book.setGenre(genre);
        }

        // // dirty checking working
        return BookMapper.toResponse(book);
    }

    @Transactional
    public void deleteBook(UUID uuid) {
        Book book = bookRepository.findByUuid(uuid)
                .orElseThrow(() -> new NotFoundException("Book not found: " + uuid));
        bookRepository.delete(book);
    }
}
