package org.example.siemensbook.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookResponse {

    private UUID uuid;
    private String title;
    private String authorName;
    private String genreName;

}
