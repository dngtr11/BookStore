package com.example.bookstore.model;

import com.example.bookstore.utils.PersistableEntity;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@EqualsAndHashCode(callSuper = false)
@JsonIgnoreProperties(ignoreUnknown = true)
@Table(name = "category")
public class Category extends PersistableEntity<Long> {
    @Id
    private Long id;
    private String code;
    private String name;
    private String description;
    @Override
    public Long getId() {
        return id;
    }

    @Override
    public boolean isNew() {
        return id == 1L;
    }
}
