package com.example.bookstore;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class BookstoreApp {
    public static void main(String[] args) {
        // Tạo EntityManagerFactory dựa trên tên persistence-unit trong persistence.xml
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("BookstorePU");
        EntityManager em = emf.createEntityManager();

        try {
            // Tạo service và thực thi logic
            BookstoreService service = new BookstoreService(em);
            service.initializeData();
            service.printPurchaseHistory();
        } finally {
            // Đóng kết nối
            if (em != null) {
                em.close();
            }
            if (emf != null) {
                emf.close();
            }
        }
    }
}
