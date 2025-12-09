package com.example.library.repository;

import com.example.library.model.Book;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface BookRepository extends MongoRepository<Book, String> {
    
    List<Book> findByPublicationYear(int year);

    List<Book> findByGenre(String genre);

    void deleteByPublicationYear(int year);
}
