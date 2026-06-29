package com.abdallah;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;

public class HomeServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		// ServletContext
		ServletContext context = getServletContext();
		// ServletConfig
		ServletConfig config = getServletConfig();

		String appName = context.getInitParameter("appName");
		String appVersion = context.getInitParameter("appVersion");
		String adminEmail = config.getInitParameter("adminEmail");
		
		// Store shared data
		context.setAttribute("loggedUsers", 5);

		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		out.println("<h2>Home Page</h2>");
		out.println("<p>App Name: " + appName + "</p>");
		out.println("<p>Version: " + appVersion + "</p>");
		out.println("<p>Admin Email: " + adminEmail + "</p>");
		out.println("<a href='profile'>Go to Profile</a>");
	}
}
