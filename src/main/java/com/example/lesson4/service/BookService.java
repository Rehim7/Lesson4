package com.example.lesson4.service;

import com.example.lesson4.dto.BookCreateDto;
import com.example.lesson4.dto.BookResponseDto;
import com.example.lesson4.exception.BookNotFoundException;
import com.example.lesson4.exception.IsbnAlreadyExistsException;
import com.example.lesson4.model.Book;
import com.example.lesson4.repository.BookRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService  {
    private final BookRepository repository;


    public BookService(BookRepository repository) {
        this.repository = repository;
    }


    public List<Book> getAllBook() {
        List<Book> books = repository.findAll();
        return books;
    }

    public BookCreateDto getBookById(Long id) {
        return repository.getBookById((id));
    }

    public BookResponseDto createBook(@Valid BookCreateDto book1) {
        repository.findBookByTitle(book1.getTitle()).ifPresent(book -> new IsbnAlreadyExistsException("Isbn already exists"));

        Book book = new Book();
        book.setTitle(book1.getTitle());
        book.setAuthor(book1.getAuthor());
        book.setIsbn(book1.getIsbn());
        book.setPublishedYear(book1.getPublishedYear());

        BookResponseDto bookResponseDto = new BookResponseDto();

        bookResponseDto.setId(book.getId());
        bookResponseDto.setAuthor(book.getAuthor());
        bookResponseDto.setTitle(book.getTitle());
        bookResponseDto.setIsbn(book.getIsbn());
        bookResponseDto.setPublishedYear(book.getPublishedYear());

        return bookResponseDto;
    }

    public void deleteBookById(Long id) {
        repository.deleteById(id);
    }

    public BookResponseDto updateBook(Long id, BookCreateDto bookCreateDto) {
        Book book = repository.findById(id).orElseThrow(() -> new BookNotFoundException("Book Not Found"));

        book.setTitle(bookCreateDto.getTitle());
        book.setAuthor(bookCreateDto.getAuthor());
        book.setIsbn(bookCreateDto.getIsbn());
        book.setPublishedYear(bookCreateDto.getPublishedYear());
        BookResponseDto bookResponseDto = new BookResponseDto();
        bookResponseDto.setId(book.getId());
        bookResponseDto.setAuthor(book.getAuthor());
        bookResponseDto.setTitle(book.getTitle());
        bookResponseDto.setIsbn(book.getIsbn());
        bookResponseDto.setPublishedYear(book.getPublishedYear());
        return bookResponseDto;
    }
















}
