package com.example.bookstore.repository;

import com.example.bookstore.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepo extends JpaRepository<Book, Long> {
    // Các phương thức truy vấn dữ liệu về sách sẽ được định nghĩa ở đây
    @Query("SELECT b FROM Book b")
    List<Book> search();
}
