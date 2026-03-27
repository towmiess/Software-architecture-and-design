package com.example.bookstore;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "AUTHOR")
public class Author {

    @Id
    @Column(name = "author_id", length = 10)
    private String authorId;

    @Column(name = "author_name")
    private String authorName;

    @Column(name = "bio")
    private String bio;

    // Đây là bên "không sở hữu" (inverse side)
    @ManyToMany(mappedBy = "authors")
    private Set<Book> books = new HashSet<>();

    // Constructor
    public Author() {}

    public Author(String authorId, String authorName) {
        this.authorId = authorId;
        this.authorName = authorName;
    }

    // Getters and Setters
    public String getAuthorId() {
        return authorId;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }
    
    // Getter này chỉ dùng nội bộ (internal) để đồng bộ
    protected Set<Book> getBooksInternal() {
        return books;
    }

    // Getter này an toàn cho bên ngoài sử dụng (read-only)
    public Set<Book> getBooks() {
        return java.util.Collections.unmodifiableSet(books);
    }
    
    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }
}