package com.example.bookstore;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Main {

    public static void main(String[] args) {
        // "bookstore-pu" là tên được định nghĩa trong persistence.xml
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("bookstore-pu");
        EntityManager em = emf.createEntityManager();

        try {
            BookstoreService service = new BookstoreService(em);
            
            System.out.println("====== BAT DAU KICH BAN TEST ======");

            // Chức năng 1, 4, 6: Tạo dữ liệu
            service.createBook("B001", "Effective Java", 45.0);
            service.createBook("B002", "Hibernate in Action", 55.0);
            service.createAuthor("A001", "Joshua Bloch");
            service.createAuthor("A002", "Gavin King");
            service.createCategory("C001", "Programming");
            service.createCategory("C002", "Software Design");
            
            System.out.println("---");

            // Chức năng 9, 10: Gán quan hệ
            service.assignAuthorToBook("B001", "A001"); // Gán Effective Java cho Joshua Bloch
            service.assignCategoryToBook("B001", "C001"); // Gán Effective Java cho Programming
            service.assignCategoryToBook("B001", "C002"); // Gán Effective Java cho Software Design

            service.assignAuthorToBook("B002", "A002"); // Gán Hibernate... cho Gavin King
            service.assignCategoryToBook("B002", "C001"); // Gán Hibernate... cho Programming
            
            System.out.println("---");

            // Chức năng 11, 12: Liệt kê (Đọc)
            service.printBooksByAuthor("A001"); // In sách của Joshua Bloch
            service.printBooksByCategory("C001"); // In sách trong mục Programming
            service.printBooksByCategory("C002"); // In sách trong mục Software Design

            System.out.println("---");

            // Chức năng 2, 7: Cập nhật
            service.updateBookPrice("B001", 49.99); // Tăng giá Effective Java
            service.updateCategoryName("C002", "Software Architecture"); // Đổi tên C002

            // Kiểm tra lại
            service.printBooksByAuthor("A001"); // In lại sách của Joshua Bloch (để thấy giá mới)
            service.printBooksByCategory("C002"); // In lại (để thấy tên danh mục mới)

            System.out.println("---");
            
            // Chức năng 3, 5, 8: Xóa
            service.deleteBook("B002"); // Xóa sách Hibernate
            
            // Kiểm tra lại
            service.printBooksByAuthor("A002"); // Gavin King giờ không còn sách nào
            service.printBooksByCategory("C001"); // Programming giờ chỉ còn 1 sách

            System.out.println("====== KET THUC KICH BAN TEST ======");

        } catch (Exception e) {
            e.printStackTrace();
            // Rollback nếu có lỗi
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
        } finally {
            em.close();
            emf.close();
        }
    }
}