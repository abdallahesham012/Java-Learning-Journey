package com.abdallah.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.websocket.Session;

import java.io.IOException;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		response.getWriter().append("Served at: ").append(request.getContextPath());

		HttpSession session = request.getSession();

		if (session != null) {
			request.getRequestDispatcher("dashboard.jsp").forward(request, response);
			return;
		}

		Cookie[] cookies = request.getCookies();
		if (cookies != null) {
			for (Cookie c : cookies) {
				if ("rememberUser".equals(c.getName())) {
					session = request.getSession(true);
					session.setAttribute("username", c.getValue());
					response.sendRedirect("dashboard");
					return;
				}
			}
		}

		response.sendRedirect("login.jsp");
	}

}
