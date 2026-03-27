package com.example.bookstore;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "CATEGORY")
public class Category {

    @Id
    @Column(name = "category_id", length = 10)
    private String categoryId;

    @Column(name = "category_name")
    private String categoryName;

    // Tương tự Author, đây là bên "không sở hữu"
    @ManyToMany(mappedBy = "categories")
    private Set<Book> books = new HashSet<>();

    // Constructor
    public Category() {}

    public Category(String categoryId, String categoryName) {
        this.categoryId = categoryId;
        this.categoryName = categoryName;
    }

    // Getters and Setters
    public String getCategoryId() {
        return categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }
    
    // Getter nội bộ
    protected Set<Book> getBooksInternal() {
        return books;
    }

    // Getter an toàn
    public Set<Book> getBooks() {
        return java.util.Collections.unmodifiableSet(books);
    }
}