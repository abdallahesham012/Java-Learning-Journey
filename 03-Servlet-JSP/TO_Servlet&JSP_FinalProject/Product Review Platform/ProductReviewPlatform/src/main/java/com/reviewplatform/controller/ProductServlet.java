package com.reviewplatform.controller;

import com.reviewplatform.model.Product;
import com.reviewplatform.dao.ProductDAO;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;

@WebServlet("/add-product")
public class ProductServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login");
            return;
        }
        
        request.getRequestDispatcher("/WEB-INF/views/add-product.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login");
            return;
        }
        
        String name = request.getParameter("name");
        String description = request.getParameter("description");
        String priceStr = request.getParameter("price");
        String categoryIdStr = request.getParameter("categoryId");
        int userId = (int) session.getAttribute("userId");
        
        try {
            double price = Double.parseDouble(priceStr);
            int categoryId = Integer.parseInt(categoryIdStr);
            
            Product product = new Product();
            product.setName(name);
            product.setDescription(description);
            product.setPrice(price);
            product.setCategoryId(categoryId);
            product.setUserId(userId);
            
            ProductDAO productDAO = new ProductDAO();
            boolean success = productDAO.addProduct(product);
            
            if (success) {
                response.sendRedirect("home");
            } else {
                request.setAttribute("error", "Failed to add product");
                request.getRequestDispatcher("/WEB-INF/views/add-product.jsp").forward(request, response);
            }
            
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Invalid price or category");
            request.getRequestDispatcher("/WEB-INF/views/add-product.jsp").forward(request, response);
        }
    }
}