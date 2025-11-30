package com.example.service;

import com.example.entity.Book;
import com.example.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    // List all books
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // Add new book
    public void saveBook(Book book) {
        bookRepository.save(book);
    }

    // Get book by ID
    public Book getBookById(Long id) {
        Optional<Book> optional = bookRepository.findById(id);
        return optional.orElse(null);
    }

    // Update existing book
    public void updateBook(Book updatedBook) {
        Book existingBook = bookRepository.findById(updatedBook.getId()).orElse(null);
        if (existingBook != null) {
            existingBook.setTitle(updatedBook.getTitle());
            existingBook.setAuthor(updatedBook.getAuthor());
            existingBook.setIsbn(updatedBook.getIsbn());
            existingBook.setPublicationYear(updatedBook.getPublicationYear());
            existingBook.setQuantity(updatedBook.getQuantity());
            bookRepository.save(existingBook);
        }
    }

    // Delete book by ID
    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }

}
