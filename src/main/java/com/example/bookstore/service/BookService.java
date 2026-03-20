package com.example.bookstore.service;

import com.example.bookstore.model.Book;

import java.util.List;

public interface BookService {
    List<Book> search();
    Book create(Book book);
    Book update(Long id, Book book);
    void delete(Long id);
}
