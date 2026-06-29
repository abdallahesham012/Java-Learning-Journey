package com.abdallah;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

public class ProfileServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		ServletContext context = getServletContext();

		String appName = context.getInitParameter("appName");
		Integer loggedUsers = (Integer) context.getAttribute("loggedUsers");

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		out.println("<h2>Profile Page</h2>");
		out.println("<p>App Name: " + appName + "</p>");
		out.println("<p>Logged Users: " + loggedUsers + "</p>");
		out.println("<a href='home'>Back to Home</a>");
	}
}
