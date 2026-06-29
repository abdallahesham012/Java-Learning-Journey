package com.abdallah;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.Authenticator;

@WebServlet("/Calculator")
public class CalculatorServlet extends HttpServlet {
  
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		
		res.setContentType("text/html");
		
		PrintWriter out = res.getWriter();
		
		double num1 = Double.valueOf(req.getParameter("num1"));
		double num2 = Double.valueOf(req.getParameter("num2"));
		String operation = req.getParameter("operation");
		double result = 0;
		switch (operation) {
		case "add" :
			result = num1 + num2;
			break;
		case "sub" :
			result = num1 - num2;
			break;
		case "mul" :
			result = num1 * num2;
			break;
		case "div":
            if (num2 == 0) {
                out.println("<h3>Error: Division by zero</h3>");
                return;
            }
            result = num1 / num2;
            break;
		case "mod" :
			result = num1 % num2;
			break;
        default:
            out.println("<h3>Invalid operation</h3>");
            return;
			
	}
		out.println("<h2>The result of " + operation + " is: " + result + "</h2>");
		out.println("<button onclick='history.back()'>Back</button>");
}
}
