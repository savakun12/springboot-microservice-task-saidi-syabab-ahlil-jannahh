package com.saidi.book_service.service;

import com.saidi.book_service.model.Book;
import com.saidi.book_service.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;

@Service
public class BookService {

    @Autowired
    private BookRepository repository;

    public List<Book> getAll() { return repository.findAll(); }

    public Book getById(Long id) { 
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Buku tidak ketemu!")); 
    }

    public Book save(Book book) { return repository.save(book); }

    public void delete(Long id) { repository.deleteById(id); }

    public Book partialUpdate(Long id, Map<String, Object> updates) {
        Book book = getById(id);
        updates.forEach((key, value) -> {
            switch (key) {
                case "title" -> book.setTitle((String) value);
                case "author" -> book.setAuthor((String) value);
                case "isbn" -> book.setIsbn((String) value);
                case "publishedDate" -> book.setPublishedDate(java.time.LocalDate.parse(value.toString()));
            }
        });
        return repository.save(book);
    }
}