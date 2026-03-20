package com.example.bookstore.model;

import com.example.bookstore.utils.PersistableEntity;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@EqualsAndHashCode(callSuper = false)
@JsonIgnoreProperties(ignoreUnknown = true)
@Table(name = "book")
public class Book extends PersistableEntity<Long> {
    @Id
    @GeneratedValue(generator = "id")
    @Column(name = "id")
    private Long id;
    private String code;
    private String name;
    private BigDecimal price; // giá bán
    private BigDecimal quantity; // số lượng
    private String description;
    private Date publicationDate; // ngày xuất bản
    private Long authorId; // id tác giả
    private Long categoryId; // id thể loại
    @Override
    public Long getId() {
        return id;
    }

    @Override
    public boolean isNew() {
        return id == 1L;
    }
}
