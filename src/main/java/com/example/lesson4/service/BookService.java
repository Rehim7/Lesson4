package com.example.lesson4.service;

import com.example.lesson4.dto.BookCreateDto;
import com.example.lesson4.dto.BookResponseDto;
import com.example.lesson4.model.Book;
import com.example.lesson4.repository.BookRepository;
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

    public BookResponseDto createBook(Book departmentRequest) {

        Book book = new Book();
        book.setTitle(departmentRequest.getTitle());
        book.setAuthor(departmentRequest.getAuthor());
        book.setIsbn(departmentRequest.getIsbn());
        book.setPublishedYear(departmentRequest.getPublishedYear());

        BookResponseDto bookResponseDto = new BookResponseDto();
        bookResponseDto.setId(book.getId());
        bookResponseDto.setAuthor(book.getAuthor());
        bookResponseDto.setTitle(book.getTitle());
        bookResponseDto.setIsbn(departmentRequest.getIsbn());
        return bookResponseDto;
    }

    public void deleteBookById(Long id) {
        repository.deleteById(id);
    }

    public BookResponseDto updateBook(Long id, BookCreateDto bookCreateDto) {
        return null;
    }
















}
