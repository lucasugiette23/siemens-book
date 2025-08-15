package org.example.siemensbook.service;

import org.example.siemensbook.dto.AuthorRequest;
import org.example.siemensbook.dto.AuthorResponse;
import org.example.siemensbook.exception.BusinessException;
import org.example.siemensbook.exception.NotFoundException;
import org.example.siemensbook.model.Author;
import org.example.siemensbook.repository.AuthorRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.*;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthorServiceTest {

    @Mock AuthorRepository authorRepository;
    @InjectMocks AuthorService authorService;

    @Test
    void create_ok() {
        AuthorRequest req = new AuthorRequest();
        req.setName("Tolkien");

        when(authorRepository.findByNameIgnoreCase("Tolkien")).thenReturn(Optional.empty());
        when(authorRepository.save(any(Author.class))).thenAnswer(inv -> {
            Author a = inv.getArgument(0);
            a.setUuid(UUID.randomUUID());
            return a;
        });

        AuthorResponse resp = authorService.create(req);

        assertEquals("Tolkien", resp.getName());
        assertNotNull(resp.getUuid());
        assertEquals(0, resp.getBooksCount());
    }

    @Test
    void create_duplicate_throws() {
        AuthorRequest req = new AuthorRequest();
        req.setName("Tolkien");
        when(authorRepository.findByNameIgnoreCase("Tolkien"))
                .thenReturn(Optional.of(Author.builder().name("Tolkien").build()));

        assertThrows(BusinessException.class, () -> authorService.create(req));
    }

    @Test
    void getByUuid_ok() {
        UUID uuid = UUID.randomUUID();
        Author a = Author.builder().uuid(uuid).name("Ursula").books(List.of()).build();
        when(authorRepository.findByUuid(uuid)).thenReturn(Optional.of(a));

        AuthorResponse resp = authorService.getByUuid(uuid);

        assertEquals(uuid, resp.getUuid());
        assertEquals("Ursula", resp.getName());
    }

    @Test
    void getByUuid_notFound() {
        UUID uuid = UUID.randomUUID();
        when(authorRepository.findByUuid(uuid)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> authorService.getByUuid(uuid));
    }

    @Test
    void update_ok_changesName() {
        UUID uuid = UUID.randomUUID();
        Author a = Author.builder().uuid(uuid).name("Old").books(List.of()).build();
        when(authorRepository.findByUuid(uuid)).thenReturn(Optional.of(a));
        when(authorRepository.findByNameIgnoreCase("New")).thenReturn(Optional.empty());

        AuthorRequest req = new AuthorRequest();
        req.setName("New");

        AuthorResponse resp = authorService.update(uuid, req);

        assertEquals("New", resp.getName());
    }

    @Test
    void delete_ok_noBooks() {
        UUID uuid = UUID.randomUUID();
        Author a = Author.builder().uuid(uuid).name("X").books(List.of()).build();
        when(authorRepository.findByUuid(uuid)).thenReturn(Optional.of(a));

        assertDoesNotThrow(() -> authorService.deleteByUuid(uuid));
        verify(authorRepository).delete(a);
    }

    @Test
    void delete_withBooks_throws() {
        UUID uuid = UUID.randomUUID();
        Author a = Author.builder().uuid(uuid).name("X").books(List.of(new org.example.siemensbook.model.Book())).build();
        when(authorRepository.findByUuid(uuid)).thenReturn(Optional.of(a));

        assertThrows(BusinessException.class, () -> authorService.deleteByUuid(uuid));
        verify(authorRepository, never()).delete(any());
    }
}