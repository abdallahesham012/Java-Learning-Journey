package com.reviewplatform.controller;

import com.reviewplatform.dao.ProductDAO;
import com.reviewplatform.model.User;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/admin")
public class AdminServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("../login");
            return;
        }
        
        User user = (User) session.getAttribute("user");
        if (!user.isAdmin()) {
            response.sendRedirect("../home");
            return;
        }
        
        ProductDAO productDAO = new ProductDAO();
        List<com.reviewplatform.model.Product> products = productDAO.getAllProducts();
        
        request.setAttribute("products", products);
        request.getRequestDispatcher("/WEB-INF/views/admin-products.jsp").forward(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("../login");
            return;
        }
        
        User user = (User) session.getAttribute("user");
        if (!user.isAdmin()) {
            response.sendRedirect("../home");
            return;
        }
        
        String action = request.getParameter("action");
        String productIdStr = request.getParameter("productId");
        
        if ("delete".equals(action) && productIdStr != null) {
            try {
                int productId = Integer.parseInt(productIdStr);
                ProductDAO productDAO = new ProductDAO();
                productDAO.deleteProduct(productId);
                
                request.setAttribute("success", "Product deleted successfully");
            } catch (NumberFormatException e) {
                request.setAttribute("error", "Invalid product ID");
            }
        }
        
        doGet(request, response);
    }
}