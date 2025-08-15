package org.example.siemensbook.service;

import org.example.siemensbook.dto.GenreRequest;
import org.example.siemensbook.dto.GenreResponse;
import org.example.siemensbook.exception.BusinessException;
import org.example.siemensbook.exception.NotFoundException;
import org.example.siemensbook.model.Genre;
import org.example.siemensbook.repository.GenreRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.*;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class GenreServiceTest {

    @Mock GenreRepository genreRepository;
    @InjectMocks GenreService genreService;

    @Test
    void create_ok() {
        GenreRequest req = new GenreRequest();
        req.setName("Fantasy");

        when(genreRepository.findByNameIgnoreCase("Fantasy")).thenReturn(Optional.empty());
        when(genreRepository.save(any(Genre.class))).thenAnswer(inv -> {
            Genre g = inv.getArgument(0);
            g.setUuid(UUID.randomUUID());
            return g;
        });

        GenreResponse resp = genreService.create(req);

        assertEquals("Fantasy", resp.getName());
        assertNotNull(resp.getUuid());
        assertEquals(0, resp.getBooksCount());
    }

    @Test
    void create_duplicate_throws() {
        GenreRequest req = new GenreRequest();
        req.setName("Fantasy");
        when(genreRepository.findByNameIgnoreCase("Fantasy"))
                .thenReturn(Optional.of(Genre.builder().name("Fantasy").build()));

        assertThrows(BusinessException.class, () -> genreService.create(req));
    }

    @Test
    void getByUuid_notFound() {
        UUID uuid = UUID.randomUUID();
        when(genreRepository.findByUuid(uuid)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> genreService.getByUuid(uuid));
    }

    @Test
    void update_ok_changesName() {
        UUID uuid = UUID.randomUUID();
        Genre g = Genre.builder().uuid(uuid).name("Old").books(List.of()).build();
        when(genreRepository.findByUuid(uuid)).thenReturn(Optional.of(g));
        when(genreRepository.findByNameIgnoreCase("New")).thenReturn(Optional.empty());

        GenreRequest req = new GenreRequest();
        req.setName("New");

        GenreResponse resp = genreService.update(uuid, req);

        assertEquals("New", resp.getName());
    }

    @Test
    void delete_withBooks_throws() {
        UUID uuid = UUID.randomUUID();
        Genre g = Genre.builder().uuid(uuid).name("X").books(List.of(new org.example.siemensbook.model.Book())).build();
        when(genreRepository.findByUuid(uuid)).thenReturn(Optional.of(g));

        assertThrows(BusinessException.class, () -> genreService.deleteByUuid(uuid));
        verify(genreRepository, never()).delete(any());
    }
}