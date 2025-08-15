package org.example.siemensbook.dto;

import lombok.Data;

import java.util.UUID;

@Data
public class BookRequest {
    private UUID uuid;
    private String title;
    private UUID authorUuid;
    private UUID genreUuid;


}
