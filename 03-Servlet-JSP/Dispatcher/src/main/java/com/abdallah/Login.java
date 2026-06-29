package com.abdallah;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/Login")
public class Login extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		
		PrintWriter out = response.getWriter();
		
		String userName = request.getParameter("username");
		String password = request.getParameter("password");
		
		if(userName.length()>0 && password.length() >= 6)
		{
			RequestDispatcher requstDispatcher = request.getRequestDispatcher("UserProfile");
			requstDispatcher.forward(request, response);
			
		}
		else {
			out.println("Please check your user or password");
			RequestDispatcher requstDispatcher = request.getRequestDispatcher("/index.html");
			requstDispatcher.include(request, response);
		}
	}

}
