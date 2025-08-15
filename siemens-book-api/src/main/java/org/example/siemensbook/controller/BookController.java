package org.example.siemensbook.controller;

import jakarta.validation.Valid;
import org.example.siemensbook.dto.BookRequest;
import org.example.siemensbook.dto.BookResponse;
import org.example.siemensbook.model.Book;
import org.example.siemensbook.service.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@CrossOrigin(origins = "http://localhost:3000") // enable for local dev CORS
@RestController
@RequestMapping("/api/v1/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public ResponseEntity<BookResponse> createBook(@RequestBody @Valid BookRequest bookRequest) throws Exception {
        var response = this.bookService.createBook(bookRequest);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{uuid}")
    public ResponseEntity<BookResponse> getBookById(@PathVariable UUID uuid) {
        var response = this.bookService.getBookByUuid(uuid);
        return ResponseEntity.ok(response);
    }

    @PutMapping
    public ResponseEntity<BookResponse> updateBook(@RequestBody @Valid BookRequest bookRequest) {
        return ResponseEntity.ok(this.bookService.updateBook(bookRequest));
    }

    @DeleteMapping("/{uuid}")
    public ResponseEntity<Void> deleteBook(@PathVariable UUID uuid) {
        this.bookService.deleteBook(uuid);
        return ResponseEntity.noContent().build();
    }

}
