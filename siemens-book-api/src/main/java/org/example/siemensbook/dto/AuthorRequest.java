package org.example.siemensbook.dto;

import lombok.Data;

import java.util.UUID;

@Data
public class AuthorRequest {
    private UUID uuid;
    private String name;

}
