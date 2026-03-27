package com.example.bookstore;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "BOOK")
public class Book {

    @Id
    @Column(name = "isbn", length = 20)
    private String isbn;

    @Column(name = "title")
    private String title;

    @Column(name = "price")
    private double price;

    // Quan hệ N-N với Author
    @ManyToMany(cascade = { CascadeType.PERSIST, CascadeType.MERGE })
    @JoinTable(
        name = "BOOK_AUTHOR_MAP", // Tên bảng liên kết
        joinColumns = @JoinColumn(name = "book_isbn"), // Khóa ngoại trỏ về Book
        inverseJoinColumns = @JoinColumn(name = "author_id") // Khóa ngoại trỏ về Author
    )
    private Set<Author> authors = new HashSet<>();

    // Quan hệ N-N với Category
    @ManyToMany(cascade = { CascadeType.PERSIST, CascadeType.MERGE })
    @JoinTable(
        name = "BOOK_CATEGORY_MAP", // Tên bảng liên kết
        joinColumns = @JoinColumn(name = "book_isbn"), // Khóa ngoại trỏ về Book
        inverseJoinColumns = @JoinColumn(name = "category_id") // Khóa ngoại trỏ về Category
    )
    private Set<Category> categories = new HashSet<>();

    // Constructor
    public Book() {}

    public Book(String isbn, String title, double price) {
        this.isbn = isbn;
        this.title = title;
        this.price = price;
    }

    // === Helper methods (Rất quan trọng để đồng bộ 2 phía) ===
    
    public void addAuthor(Author author) {
        this.authors.add(author);
        author.getBooksInternal().add(this);
    }

    public void removeAuthor(Author author) {
        this.authors.remove(author);
        author.getBooksInternal().remove(this);
    }

    public void addCategory(Category category) {
        this.categories.add(category);
        category.getBooksInternal().add(this);
    }
    
    public void removeCategory(Category category) {
        this.categories.remove(category);
        category.getBooksInternal().remove(this);
    }

    // === Getters and Setters ===
    
    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Set<Author> getAuthors() {
        return authors;
    }

    public Set<Category> getCategories() {
        return categories;
    }
}