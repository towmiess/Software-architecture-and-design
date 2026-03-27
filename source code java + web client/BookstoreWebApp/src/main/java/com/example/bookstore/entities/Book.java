package com.example.bookstore.entities;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Book {

    @Id
    private String isbn;
    private String title;
    private double price;

    @ManyToMany(mappedBy = "purchasedBooks")
    private Set<Customer> customers = new HashSet<>();

    public Book() {}

    public Book(String isbn, String title, double price) {
        this.isbn = isbn;
        this.title = title;
        this.price = price;
    }

    // Getters and Setters
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public Set<Customer> getCustomers() { return customers; }
}
