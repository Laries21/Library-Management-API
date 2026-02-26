package com.Library_Management_API.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Library_Management_API.entity.Book;

import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {

    Optional<Book> findByIsbn(String isbn);

    List<Book> findByCategoryId(Long categoryId);
}
