package com.Library_Management_API.controller;

import org.springframework.web.bind.annotation.*;

import com.Library_Management_API.entity.Book;
import com.Library_Management_API.service.BookService;

import jakarta.validation.Valid;
import java.util.List;


@RestController
@RequestMapping("/books")
public class BookController {

    private BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    @GetMapping
    public List<Book> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Book getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping("/category/{categoryId}")
    public List<Book> getByCategory(@PathVariable Long categoryId) {
        return service.getByCategory(categoryId);
    }

    @PostMapping
    public Book create(@Valid @RequestBody Book book) {
        return service.create(book);
    }

    @PutMapping("/{id}")
    public Book update(@PathVariable Long id,
                       @Valid @RequestBody Book book) {
        return service.update(id, book);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
