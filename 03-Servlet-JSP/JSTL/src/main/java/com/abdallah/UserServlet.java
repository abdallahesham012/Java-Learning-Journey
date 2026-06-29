package com.abdallah;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.util.Date;

@WebServlet("/users")
public class UserServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Core Data
        request.setAttribute("name", "Abdallah");
        request.setAttribute("age", 22);
        
        // List of users for forEach
        List<String> users = List.of("Ali", "Omar", "Dodo");
        request.setAttribute("users", users);

        // Grade example for choose
        int grade = 85;
        request.setAttribute("grade", grade);

        // Current date for fmt
        request.setAttribute("now", new Date());

        // String for functions
        request.setAttribute("email", "abdalla.hesham135@gmail.com");
        request.setAttribute("username", "abdallah_hesham");

        request.getRequestDispatcher("users.jsp").forward(request, response);
    }
}
