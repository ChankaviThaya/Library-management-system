package com.example.library.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Document(collection = "books")
public class Book {
    
    @Id
    private String id;

    private String title;
    private String author;
    private String genre;
    private int publicationYear;
}
