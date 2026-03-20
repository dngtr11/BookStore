package com.example.bookstore.controller;

import com.example.bookstore.model.Book;
import com.example.bookstore.service.BookService;
import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/book")
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Controller {
    private final BookService bookService;
    public Controller(BookService bookService) {
        this.bookService = bookService;
    }

    public List<Book> search(
//            @RequestHeader(name = "cid", defaultValue = "0") Long cid,
//            @RequestHeader(name = "uid", defaultValue = "") String uid,
//            @RequestParam(name = "search", defaultValue = "#") String search,
//            @RequestParam(name = "categoryType", defaultValue = "#") String categoryType,
//            Pageable pageable
    ) {
        try {
            return bookService.search();
        } catch (Exception e) {
            return null;
        }
    }
}
