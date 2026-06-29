package com.abdallah;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/StudentServlet")
public class StudentServlet extends HttpServlet {

    private final StudentQuery studentQuery = new StudentQuery();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        try {
            if ("delete".equals(action)) {
                int id = Integer.parseInt(request.getParameter("id"));
                studentQuery.deleteStudent(id);
                response.sendRedirect("student.jsp?message=Student deleted successfully&type=success");
            } else {
                response.sendRedirect("student.jsp");
            }
        } catch (Exception e) {
            response.sendRedirect("student.jsp?message=" + e.getMessage() + "&type=danger");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        try {
            if ("insert".equals(action)) {
                Student s = new Student(
                        request.getParameter("name"),
                        request.getParameter("email"),
                        request.getParameter("phone")
                );
                studentQuery.insertStudent(s);
                response.sendRedirect("student.jsp?message=Student added successfully&type=success");
            } else if ("update".equals(action)) {
                int id = Integer.parseInt(request.getParameter("id"));
                Student s = new Student(
                        id,
                        request.getParameter("name"),
                        request.getParameter("email"),
                        request.getParameter("phone")
                );
                studentQuery.updateStudent(s);
                response.sendRedirect("student.jsp?message=Student updated successfully&type=success");
            }
        } catch (Exception e) {
            response.sendRedirect("student.jsp?message=" + e.getMessage() + "&type=danger");
        }
    }
}
