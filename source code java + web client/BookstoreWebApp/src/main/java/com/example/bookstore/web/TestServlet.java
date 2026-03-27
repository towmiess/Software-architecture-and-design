package com.example.bookstore.web;

import com.example.bookstore.entities.Book;
import com.example.bookstore.entities.Customer;
import com.example.bookstore.services.BookstoreServiceBean;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet(name = "TestServlet", urlPatterns = {"/test"})
public class TestServlet extends HttpServlet {

    @EJB
    private BookstoreServiceBean bookstoreService;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        response.setContentType("text/html;charset=UTF-8");
        
        bookstoreService.initializeData();
        
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Lịch sử Mua hàng</title>");            
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>--- LỊCH SỬ MUA HÀNG ---</h1>");

            List<Customer> customers = bookstoreService.getAllCustomers();
            for (Customer customer : customers) {
                out.println("<h3>Lịch sử mua hàng của khách hàng: " + customer.getName() + "</h3>");
                if (customer.getPurchasedBooks().isEmpty()) {
                    out.println("<p>Chưa mua sách nào.</p>");
                } else {
                    out.println("<ul>");
                    for (Book book : customer.getPurchasedBooks()) {
                        out.println("<li>" + book.getTitle() + " (ISBN: " + book.getIsbn() + ")</li>");
                    }
                    out.println("</ul>");
                }
            }
            out.println("</body>");
            out.println("</html>");
        }
    }
}