package org.example.siemensbook.controller;

import org.example.siemensbook.dto.AuthorRequest;
import org.example.siemensbook.dto.AuthorResponse;
import org.example.siemensbook.service.AuthorService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.*;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.*;

import static org.mockito.ArgumentMatchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = AuthorController.class)
class AuthorControllerTest {

    @Autowired MockMvc mvc;
    @MockBean AuthorService authorService;

    @Test
    void create_returns201() throws Exception {
        AuthorResponse resp = new AuthorResponse(UUID.randomUUID(), "Tolkien", 0);
        Mockito.when(authorService.create(any(AuthorRequest.class))).thenReturn(resp);

        mvc.perform(post("/api/v1/authors")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""

                                {"name":"Tolkien"}"""))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Tolkien"));
    }

    @Test
    void get_returns200() throws Exception {
        UUID id = UUID.randomUUID();
        Mockito.when(authorService.getByUuid(id)).thenReturn(new AuthorResponse(id, "Ursula", 0));

        mvc.perform(get("/api/v1/authors/{uuid}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Ursula"));
    }

    @Test
    void update_returns200() throws Exception {
        UUID id = UUID.randomUUID();
        Mockito.when(authorService.update(eq(id), any(AuthorRequest.class)))
                .thenReturn(new AuthorResponse(id, "New", 0));

        mvc.perform(put("/api/v1/authors/{uuid}", id)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"name":"New"}"""))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("New"));
    }

    @Test
    void delete_returns204() throws Exception {
        UUID id = UUID.randomUUID();
        mvc.perform(delete("/api/v1/authors/{uuid}", id))
                .andExpect(status().isNoContent());
    }
}