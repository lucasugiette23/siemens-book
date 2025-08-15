package org.example.siemensbook.controller;

import lombok.RequiredArgsConstructor;
import org.example.siemensbook.dto.AuthorRequest;
import org.example.siemensbook.dto.GenreRequest;
import org.example.siemensbook.dto.GenreResponse;
import org.example.siemensbook.service.AuthorService;
import org.example.siemensbook.service.GenreService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@CrossOrigin(origins = "http://localhost:3000") // enable for local dev CORS
@RestController
@RequestMapping("/api/v1/genres")
@RequiredArgsConstructor
public class GenreController {

    private final GenreService genreService;

    @PostMapping
    public ResponseEntity<GenreResponse> create(@RequestBody GenreRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(genreService.create(request));
    }

    @GetMapping("/{uuid}")
    public ResponseEntity<GenreResponse> get(@PathVariable UUID uuid) {
        return ResponseEntity.ok(genreService.getByUuid(uuid));
    }

    @GetMapping
    public ResponseEntity<Page<GenreResponse>> list(@PageableDefault(size = 10, sort = "name") Pageable pageable) {
        return ResponseEntity.ok(genreService.list(pageable));
    }

    @PutMapping("/{uuid}")
    public ResponseEntity<GenreResponse> update(@PathVariable UUID uuid,
                                                @RequestBody GenreRequest request) {
        return ResponseEntity.ok(genreService.update(uuid, request));
    }

    @DeleteMapping("/{uuid}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID uuid) {
        genreService.deleteByUuid(uuid);
    }
}
