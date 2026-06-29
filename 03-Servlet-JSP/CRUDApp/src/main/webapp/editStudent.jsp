<%@ page import="com.abdallah.Student, com.abdallah.StudentQuery" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    String idParam = request.getParameter("id");
    StudentQuery studentQuery = new StudentQuery();
    Student s = null;
    if(idParam != null) {
        int id = Integer.parseInt(idParam);
        for(Student st : studentQuery.readStudents()) {
            if(st.getId() == id) {
                s = st;
                break;
            }
        }
    }
    if(s == null) {
        response.sendRedirect("student.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Edit Student</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.1/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="p-5">
<div class="container">
    <h1 class="mb-4">Edit Student</h1>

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

    <form method="post" action="StudentServlet">
        <input type="hidden" name="action" value="update">
        <input type="hidden" name="id" value="<%= s.getId() %>">
        <div class="mb-3">
            <label class="form-label">Name</label>
            <input type="text" class="form-control" name="name" value="<%= s.getName() %>" required>
        </div>
        <div class="mb-3">
            <label class="form-label">Email</label>
            <input type="email" class="form-control" name="email" value="<%= s.getEmail() %>" required>
        </div>
        <div class="mb-3">
            <label class="form-label">Phone</label>
            <input type="text" class="form-control" name="phone" value="<%= s.getPhone() %>" required>
        </div>
        <button type="submit" class="btn btn-primary">Update Student</button>
        <a href="student.jsp" class="btn btn-secondary ms-2">Cancel</a>
    </form>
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
            setTimeout(() => alertNode.remove(), 500);
        }
    }, 3000);
</script>
</body>
</html>
