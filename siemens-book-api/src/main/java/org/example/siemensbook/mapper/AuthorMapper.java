package org.example.siemensbook.mapper;

import org.example.siemensbook.dto.AuthorResponse;
import org.example.siemensbook.model.Author;
import org.springframework.stereotype.Component;

@Component
public class AuthorMapper {

    public static AuthorResponse toResponse(Author a) {
        long booksCount = (a.getBooks() == null) ? 0L : a.getBooks().size();
        return new AuthorResponse(a.getUuid(), a.getName(), booksCount);
    }

    public AuthorResponse toResponseNotStatic(Author a) {
        long booksCount = (a.getBooks() == null) ? 0L : a.getBooks().size();
        return new AuthorResponse(a.getUuid(), a.getName(), booksCount);
    }
}
