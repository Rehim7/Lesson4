package com.example.lesson4.controller;

import com.example.lesson4.dto.BookCreateDto;
import com.example.lesson4.dto.BookResponseDto;
import com.example.lesson4.model.Book;
import com.example.lesson4.service.BookService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/book")
@RequiredArgsConstructor
public class BookController {
    private final BookService bookService;


    @GetMapping("/allBooks")
    public List<Book> getAllBooks() {
        return  bookService.getAllBook();
    }
    @GetMapping("/getBook/{id}")
    public BookCreateDto getBookById(@Valid @PathVariable Long id) {
        return bookService.getBookById(id);
    }

    @PostMapping("/createBook")
    @ResponseStatus(HttpStatus.CREATED)
    public BookResponseDto createBook( @RequestBody BookCreateDto book) {
        return bookService.createBook(book);
    }

    @DeleteMapping("/delete/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteBookById(@Valid @PathVariable Long id) {
         bookService.deleteBookById(id);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<BookResponseDto> updateBook(@Valid @RequestBody BookCreateDto book, @PathVariable Long id) {
        BookResponseDto bookResponseDto = bookService.updateBook(id, book);
        return new ResponseEntity<>(bookResponseDto, HttpStatus.OK);
    }

    @DeleteMapping("/cache")
    public  void deleteAllBooks() {
        bookService.cacheEvict();
    }
}
