package org.example.siemensbook.controller;

import lombok.RequiredArgsConstructor;
import org.example.siemensbook.dto.AuthorRequest;
import org.example.siemensbook.dto.AuthorResponse;
import org.example.siemensbook.service.AuthorService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:3000") // enable for local dev CORS
@RestController
@RequestMapping("/api/v1/authors")
@RequiredArgsConstructor
@Validated
public class AuthorController {

    private final AuthorService authorService;

    @PostMapping
    public ResponseEntity<AuthorResponse> create(@RequestBody AuthorRequest request) {
        AuthorResponse response = authorService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{uuid}")
    public ResponseEntity<AuthorResponse> get(@PathVariable java.util.UUID uuid) {
        return ResponseEntity.ok(authorService.getByUuid(uuid));
    }

    @GetMapping
    public ResponseEntity<Page<AuthorResponse>> list(
            @PageableDefault(size = 10, sort = "name") Pageable pageable
    ) {
        return ResponseEntity.ok(authorService.list(pageable));
    }


    @PutMapping("/{uuid}")
    public ResponseEntity<AuthorResponse> update(
            @PathVariable java.util.UUID uuid,
            @RequestBody AuthorRequest request
    ) {
        return ResponseEntity.ok(authorService.update(uuid, request));
    }

    @DeleteMapping("/{uuid}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable java.util.UUID uuid) {
        authorService.deleteByUuid(uuid);
    }
}
