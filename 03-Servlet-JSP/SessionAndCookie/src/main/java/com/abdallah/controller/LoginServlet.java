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
import java.lang.ProcessBuilder.Redirect;
import java.net.CookieHandler;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String username = request.getParameter("username");
		String password = request.getParameter("password");
		String rememberMe = request.getParameter("remember");

		if (username.equals("admin") && password.equals("123")) {
			HttpSession session = request.getSession();
			session.setAttribute("username", username);

			if (rememberMe != null) {
				Cookie cookie = new Cookie("rememberUser", username);
				cookie.setMaxAge(60 * 60 * 24);
				cookie.setPath("/");
				response.addCookie(cookie);
			}

			response.sendRedirect("dashboard");
		} else {
			response.sendRedirect("login.jsp?error=true");
		}

	}

}
