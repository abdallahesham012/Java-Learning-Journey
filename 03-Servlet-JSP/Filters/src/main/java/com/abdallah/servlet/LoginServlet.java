package com.abdallah.servlet;

import com.abdallah.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(request, response);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String username = request.getParameter("username");
		String password = request.getParameter("password");

		if (username.equals("admin") && password.equals("123")) {

			HttpSession session = request.getSession(true);

			User user = new User(username, "ADMIN");
			session.setAttribute("user", user);

			response.sendRedirect(request.getContextPath() + "/dashboard");

		} else if ("user".equals(username) && "123".equals(password)) {

			HttpSession session = request.getSession(true);
			session.setAttribute("user", new User(username, "USER"));

			response.sendRedirect(request.getContextPath() + "/dashboard");

		} else {
			response.sendRedirect(request.getContextPath() + "/login?error=true");
		}
	}
}
