package com.Library_Management_API.service;

import org.springframework.stereotype.Service;

import com.Library_Management_API.entity.Book;
import com.Library_Management_API.repository.BookRepository;
import com.Library_Management_API.repository.CategoryRepository;

import java.util.List;

@Service
public class BookService {

    private BookRepository bookRepository;
    private CategoryRepository categoryRepository;

    public BookService(BookRepository bookRepository,
                       CategoryRepository categoryRepository) {
        this.bookRepository = bookRepository;
        this.categoryRepository = categoryRepository;
    }

    public List<Book> getAll() {
        return bookRepository.findAll();
    }

    public Book getById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));
    }

    public List<Book> getByCategory(Long categoryId) {
        return bookRepository.findByCategoryId(categoryId);
    }

    public Book create(Book book) {

        if (!categoryRepository.existsById(book.getCategoryId())) {
            throw new RuntimeException("Invalid Category ID");
        }

        if (bookRepository.findByIsbn(book.getIsbn()).isPresent()) {
            throw new RuntimeException("ISBN must be unique");
        }

        return bookRepository.save(book);
    }

    public Book update(Long id, Book book) {

        Book existing = getById(id);

        if (!categoryRepository.existsById(book.getCategoryId())) {
            throw new RuntimeException("Invalid Category ID");
        }

        existing.setBookName(book.getBookName());
        existing.setAuthor(book.getAuthor());
        existing.setIsbn(book.getIsbn());
        existing.setPublishedDate(book.getPublishedDate());
        existing.setCategoryId(book.getCategoryId());

        return bookRepository.save(existing);
    }

    public void delete(Long id) {
        bookRepository.deleteById(id);
    }
}
