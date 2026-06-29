package com.reviewplatform.controller;

import com.reviewplatform.dao.ProductDAO;
import com.reviewplatform.dao.ReviewDAO;
import com.reviewplatform.model.Product;
import com.reviewplatform.model.Review;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/product-detail")
public class ProductDetailServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String idStr = request.getParameter("id");
        
        if (idStr == null || idStr.trim().isEmpty()) {
            response.sendRedirect("home");
            return;
        }
        
        try {
            int productId = Integer.parseInt(idStr);
            
            ProductDAO productDAO = new ProductDAO();
            ReviewDAO reviewDAO = new ReviewDAO();
            
            Product product = productDAO.getProductById(productId);
            List<Review> reviews = reviewDAO.getProductReviews(productId);
            
            if (product == null) {
                response.sendRedirect("home");
                return;
            }
            
            request.setAttribute("product", product);
            request.setAttribute("reviews", reviews);
            request.getRequestDispatcher("/WEB-INF/views/product-detail.jsp").forward(request, response);
            
        } catch (NumberFormatException e) {
            response.sendRedirect("home");
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login");
            return;
        }
        
        String productIdStr = request.getParameter("productId");
        String ratingStr = request.getParameter("rating");
        String comment = request.getParameter("comment");
        
        try {
            int productId = Integer.parseInt(productIdStr);
            int rating = Integer.parseInt(ratingStr);
            int userId = (int) session.getAttribute("userId");
            
            if (rating < 1 || rating > 5) {
                response.sendRedirect("product-detail?id=" + productId);
                return;
            }
            
            Review review = new Review();
            review.setProductId(productId);
            review.setUserId(userId);
            review.setRating(rating);
            review.setComment(comment);
            
            ReviewDAO reviewDAO = new ReviewDAO();
            reviewDAO.addReview(review);
            
            response.sendRedirect("product-detail?id=" + productId);
            
        } catch (NumberFormatException e) {
            response.sendRedirect("home");
        }
    }
}