package com.abdallah;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;

@WebServlet("/Search")
public class Search extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
		
		// 1. Get user input from the form
        String query = request.getParameter("q");
        String platform = request.getParameter("platform");

        // 2. Validation: If query is empty, go back to home page
        if (query == null || query.trim().isEmpty()) {
            response.sendRedirect("index.jsp");
            return;
        }

        // 3. URL Encoding: Converts spaces to "+" so the link doesn't break
        String encodedQuery = URLEncoder.encode(query, "UTF-8");
        
        String destinationUrl = "";

        // 4. Logic: Choose the destination based on the selected platform
        if ("gmail".equalsIgnoreCase(platform)) {
            // Searches inside your personal Gmail
            destinationUrl = "https://mail.google.com/mail/u/0/#search/" + encodedQuery;
        } 
        else if ("github".equalsIgnoreCase(platform)) {
            // Searches only within your GitHub account: abdallahesham012
            destinationUrl = "https://github.com/search?q=user:abdallahesham012+" + encodedQuery;
        } 
        else {
            // Default option: Google Search
            destinationUrl = "https://www.google.com/search?q=" + encodedQuery;
        }

        // 5. Final Step: The Redirect
        response.sendRedirect(destinationUrl);
    }

}
