package org.example.siemensbook.mapper;

import org.example.siemensbook.dto.BookRequest;
import org.example.siemensbook.dto.BookResponse;
import org.example.siemensbook.model.Book;
import org.springframework.stereotype.Component;

@Component
public class BookMapper {

    //didn't use mapStruct because it was a small project
    public static Book toEntity(BookResponse req) {
        return new Book(null, req.getUuid(), req.getTitle(), null, null);
    }
    public static BookResponse toResponse(Book entity) {
        return new BookResponse(entity.getUuid(), entity.getTitle(), entity.getAuthor().getName(), entity.getGenre().getName());
    }

}
