package com.example.bookstore.services;

import com.example.bookstore.entities.Book;
import com.example.bookstore.entities.Customer;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class BookstoreServiceBean {

    @PersistenceContext(unitName = "BookstorePU")
    private EntityManager em;

    public void initializeData() {
        // Kiểm tra xem dữ liệu đã tồn tại chưa để tránh thêm lại
        if (em.find(Customer.class, "C001") != null) {
            return;
        }
        
        Customer customer1 = new Customer("C001", "Nguyen Van A");
        Book book1 = new Book("978-0321125217", "Core J2EE Patterns", 55.00);
        Book book2 = new Book("978-1932394153", "Hibernate in Action", 49.99);

        customer1.addPurchasedBook(book1);
        customer1.addPurchasedBook(book2);

        em.persist(book1);
        em.persist(book2);
        em.persist(customer1);
    }

    public List<Customer> getAllCustomers() {
        // Dùng JOIN FETCH để tải luôn danh sách sách, tránh lỗi LazyInitializationException
        return em.createQuery("SELECT DISTINCT c FROM Customer c LEFT JOIN FETCH c.purchasedBooks", Customer.class)
                 .getResultList();
    }
}