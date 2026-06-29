package com.reviewplatform.controller;

import com.reviewplatform.dao.ProductDAO;
import com.reviewplatform.model.Product;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import java.util.List;

@WebServlet({"/", "/home"})
public class HomeServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        ProductDAO productDAO = new ProductDAO();
        List<Product> products = productDAO.getAllProducts();
        
        request.setAttribute("products", products);
        request.getRequestDispatcher("/WEB-INF/views/home.jsp").forward(request, response);
    }
}