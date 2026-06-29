<%@ page import="java.util.List, com.abdallah.Student, com.abdallah.StudentQuery" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    StudentQuery studentQuery = new StudentQuery();
    List<Student> students = studentQuery.readStudents();
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Student Management</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.1/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="p-5">
<div class="container">
    <h1 class="mb-4">Student Management</h1>

    <%-- Alert Messages --%>
    <%
        String message = request.getParameter("message");
        String type = request.getParameter("type");
        if(message != null && type != null) {
    %>
    <div class="alert alert-<%= type %> alert-dismissible fade show" role="alert">
        <%= message %>
        <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
    </div>
    <% } %>

    <%-- Add Student Form --%>
    <h3>Add New Student</h3>
    <form method="post" action="StudentServlet">
        <input type="hidden" name="action" value="insert">
        <div class="mb-3">
            <label class="form-label">Name</label>
            <input type="text" class="form-control" name="name" required>
        </div>
        <div class="mb-3">
            <label class="form-label">Email</label>
            <input type="email" class="form-control" name="email" required>
        </div>
        <div class="mb-3">
            <label class="form-label">Phone</label>
            <input type="text" class="form-control" name="phone" required>
        </div>
        <button type="submit" class="btn btn-success">Add Student</button>
    </form>

    <hr>

    <%-- Students Table --%>
    <h3>Students List</h3>
    <table class="table table-striped">
        <thead>
        <tr>
            <th>ID</th><th>Name</th><th>Email</th><th>Phone</th><th>Actions</th>
        </tr>
        </thead>
        <tbody>
        <% for(Student s : students) { %>
            <tr>
                <td><%= s.getId() %></td>
                <td><%= s.getName() %></td>
                <td><%= s.getEmail() %></td>
                <td><%= s.getPhone() %></td>
                <td>
                    <a href="editStudent.jsp?id=<%= s.getId() %>" class="btn btn-sm btn-primary">Edit</a>
                    <a href="StudentServlet?action=delete&id=<%= s.getId() %>" class="btn btn-sm btn-danger"
                       onclick="return confirm('Are you sure?')">Delete</a>
                </td>
            </tr>
        <% } %>
        </tbody>
    </table>
</div>

<!-- Bootstrap JS & Popper -->
<script src="https://cdn.jsdelivr.net/npm/@popperjs/core@2.11.8/dist/umd/popper.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.1/dist/js/bootstrap.min.js"></script>

<!-- Auto hide alert after 3 seconds -->
<script>
    window.setTimeout(function() {
        const alertNode = document.querySelector('.alert');
        if(alertNode){
            alertNode.classList.remove('show');
            alertNode.classList.add('fade');
            setTimeout(() => alertNode.remove(), 500); // remove element after fade
        }
    }, 3000);
</script>
</body>
</html>
