package com.example.lesson4.repository;

import com.example.lesson4.dto.BookCreateDto;
import com.example.lesson4.dto.BookResponseDto;
import com.example.lesson4.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {
    boolean existsByIsbn(String isbn);

    BookCreateDto getBookById(Long id);

    Optional<Book> findBookByTitle(String title);
}