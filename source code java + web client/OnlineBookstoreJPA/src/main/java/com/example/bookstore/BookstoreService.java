package com.example.bookstore;

import jakarta.persistence.EntityManager;
import java.util.List;

public class BookstoreService {

    private EntityManager em;

    public BookstoreService(EntityManager em) {
        this.em = em;
    }

    /**
     * Khởi tạo dữ liệu mẫu: tạo khách hàng, sách và ghi nhận lịch sử mua hàng.
     */
    public void initializeData() {
        em.getTransaction().begin();

        // Tạo các thực thể
        Customer customer1 = new Customer("C001", "Nguyen Van A");
        Book book1 = new Book("978-0321125217", "Core J2EE Patterns", 55.00);
        Book book2 = new Book("978-1932394153", "Hibernate in Action", 49.99);

        // Ghi nhận khách hàng C001 mua 2 cuốn sách
        customer1.addPurchasedBook(book1);
        customer1.addPurchasedBook(book2);

        // Lưu các thực thể vào CSDL
        em.persist(book1);
        em.persist(book2);
        em.persist(customer1);

        em.getTransaction().commit();
    }

    /**
     * In lịch sử mua hàng của tất cả khách hàng.
     */
    public void printPurchaseHistory() {
        // Truy vấn tất cả khách hàng
        List<Customer> customers = em.createQuery("SELECT c FROM Customer c", Customer.class).getResultList();

        System.out.println("--- LỊCH SỬ MUA HÀNG ---");
        for (Customer customer : customers) {
            System.out.println("\nLịch sử mua hàng của khách hàng: " + customer.getName() + " (ID: " + customer.getCustomerId() + ")");
            if (customer.getPurchasedBooks().isEmpty()) {
                System.out.println("  (Chưa mua sách nào)");
            } else {
                for (Book book : customer.getPurchasedBooks()) {
                    System.out.println("  - " + book.getTitle() + " (ISBN: " + book.getIsbn() + ")");
                }
            }
        }
    }
}
