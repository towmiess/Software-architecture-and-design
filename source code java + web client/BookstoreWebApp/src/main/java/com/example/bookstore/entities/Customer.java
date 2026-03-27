package com.example.bookstore.entities;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Customer {

    @Id
    private String customerId;
    private String name;

    @ManyToMany
    @JoinTable(
        name = "CUSTOMER_BOOK_HISTORY", // Bảng trung gian cho lịch sử mua hàng
        joinColumns = @JoinColumn(name = "customerId"),
        inverseJoinColumns = @JoinColumn(name = "book_isbn")
    )
    private Set<Book> purchasedBooks = new HashSet<>();

    public Customer() {}

    public Customer(String customerId, String name) {
        this.customerId = customerId;
        this.name = name;
    }

    // Getters and Setters
    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Set<Book> getPurchasedBooks() { return purchasedBooks; }

    // Phương thức nghiệp vụ để thêm sách đã mua
    public void addPurchasedBook(Book book) {
        purchasedBooks.add(book);
    }
}
