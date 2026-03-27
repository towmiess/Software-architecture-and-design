package com.example.bookstore;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.util.Set;

public class BookstoreService {

    private EntityManager em;

    public BookstoreService(EntityManager em) {
        this.em = em;
    }

    // === 1. Tạo Sách mới ===
    public Book createBook(String isbn, String title, double price) {
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        
        Book book = new Book(isbn, title, price);
        em.persist(book);
        
        tx.commit();
        System.out.println("DA TAO SACH: " + title);
        return book;
    }

    // === 2. Update Sách ===
    public Book updateBookPrice(String isbn, double newPrice) {
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        
        Book book = em.find(Book.class, isbn);
        if (book != null) {
            book.setPrice(newPrice);
            em.merge(book);
            System.out.println("DA CAP NHAT GIA SACH: " + book.getTitle());
        } else {
            System.out.println("LOI: Khong tim thay sach voi ISBN " + isbn);
        }
        
        tx.commit();
        return book;
    }

    // === 3. Xóa Sách ===
    public void deleteBook(String isbn) {
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        
        Book book = em.find(Book.class, isbn);
        if (book != null) {
            em.remove(book);
            System.out.println("DA XOA SACH: " + book.getTitle());
        } else {
            System.out.println("LOI: Khong tim thay sach voi ISBN " + isbn);
        }
        
        tx.commit();
    }

    // === 4. Tạo Tác giả mới ===
    public Author createAuthor(String authorId, String name) {
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        
        Author author = new Author(authorId, name);
        em.persist(author);
        
        tx.commit();
        System.out.println("DA TAO TAC GIA: " + name);
        return author;
    }

    // === 5. Xóa Tác giả ===
    public void deleteAuthor(String authorId) {
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        
        Author author = em.find(Author.class, authorId);
        if (author != null) {
            em.remove(author);
            System.out.println("DA XOA TAC GIA: " + author.getAuthorName());
        }
        
        tx.commit();
    }
    
    // === 6. Tạo Danh mục mới ===
    public Category createCategory(String categoryId, String name) {
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        
        Category category = new Category(categoryId, name);
        em.persist(category);
        
        tx.commit();
        System.out.println("DA TAO DANH MUC: " + name);
        return category;
    }
    
    // === 7. Sửa Danh mục ===
    public Category updateCategoryName(String categoryId, String newName) {
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        
        Category category = em.find(Category.class, categoryId);
        if (category != null) {
            category.setCategoryName(newName);
            em.merge(category);
            System.out.println("DA CAP NHAT DANH MUC: " + newName);
        }
        
        tx.commit();
        return category;
    }
    
    // === 8. Xóa Danh mục ===
    public void deleteCategory(String categoryId) {
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        
        Category category = em.find(Category.class, categoryId);
        if (category != null) {
            em.remove(category);
            System.out.println("DA XOA DANH MUC: " + category.getCategoryName());
        }
        
        tx.commit();
    }

    // === 9. Gán Tác giả cho Sách ===
    public void assignAuthorToBook(String isbn, String authorId) {
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        
        Book book = em.find(Book.class, isbn);
        Author author = em.find(Author.class, authorId);
        
        if (book != null && author != null) {
            book.addAuthor(author);
            em.merge(book);
            System.out.println("DA GAN TAC GIA '" + author.getAuthorName() + "' cho SACH '" + book.getTitle() + "'");
        } else {
            System.out.println("LOI: Khong tim thay Sach hoac Tac gia");
        }
        
        tx.commit();
    }
    
    // === 10. Gán Danh mục cho Sách ===
    public void assignCategoryToBook(String isbn, String categoryId) {
        EntityTransaction tx = em.getTransaction();
        tx.begin();
        
        Book book = em.find(Book.class, isbn);
        Category category = em.find(Category.class, categoryId);
        
        if (book != null && category != null) {
            book.addCategory(category);
            em.merge(book);
            System.out.println("DA GAN DANH MUC '" + category.getCategoryName() + "' cho SACH '" + book.getTitle() + "'");
        } else {
            System.out.println("LOI: Khong tim thay Sach hoac Danh muc");
        }
        
        tx.commit();
    }
    
    // === 11. Liệt kê Sách theo Tác giả ===
    public void printBooksByAuthor(String authorId) {
        Author author = em.find(Author.class, authorId);
        
        if (author != null) {
            System.out.println("\n--- SACH CUA TAC GIA: " + author.getAuthorName() + " ---");
            Set<Book> books = author.getBooks();
            if (books.isEmpty()) {
                System.out.println("\t(Khong co sach nao)");
            } else {
                for (Book book : books) {
                    System.out.println("\t- " + book.getTitle() + " (Gia: " + book.getPrice() + ")");
                }
            }
        } else {
            System.out.println("LOI: Khong tim thay tac gia " + authorId);
        }
    }
    
    // === 12. Liệt kê Sách theo Danh mục ===
    public void printBooksByCategory(String categoryId) {
        Category category = em.find(Category.class, categoryId);
        
        if (category != null) {
            System.out.println("\n--- SACH TRONG DANH MUC: " + category.getCategoryName() + " ---");
            Set<Book> books = category.getBooks();
            if (books.isEmpty()) {
                System.out.println("\t(Khong co sach nao)");
            } else {
                for (Book book : books) {
                    System.out.println("\t- " + book.getTitle() + " (Gia: " + book.getPrice() + ")");
                }
            }
        } else {
            System.out.println("LOI: Khong tim thay danh muc " + categoryId);
        }
    }
}