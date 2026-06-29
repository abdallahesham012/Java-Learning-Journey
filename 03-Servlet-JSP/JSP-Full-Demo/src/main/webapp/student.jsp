<%@ page language="java"
         contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"
         import="java.util.Date, java.util.ArrayList"
         session="true"
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Student Result</title>
</head>
<body>

<!-- ================= INCLUDE DIRECTIVE ================= -->
<%@ include file="header.jsp" %>

<!-- ================= DECLARATION TAG ================= -->
<%!
    String studentName = "Abdallah Hesham Gomaa";
    
    boolean isPassed(int degree) {
        return degree >= 50;
    }
%>

<!-- ================= SCRIPTLET TAG ================= -->
<%
    int degree = 90;
    String status = isPassed(degree)?"Passed":"Failed";

    ArrayList<String> subjects = new ArrayList<>();
    subjects.add("Java");
    subjects.add("JSP");
    subjects.add("Servlet");
%>

<h3>Student Information</h3>

<!-- ================= EXPRESSION TAG ================= -->
<p>Name: <strong><%= studentName %></strong></p>
<p>Degree: <strong><%= degree %></strong></p>
<p>Status: <strong><%= status %></strong></p>

<p>Date: <strong><%= new Date() %></strong></p>

<hr>

<ul>
<%
    for (String sub : subjects) {
%>
    <li><%= sub %></li>
<%
    }
%>
</ul>

<!-- ================= JSP INCLUDE STANDARD ACTION ================= -->
<jsp:include page="footer.jsp" />

</body>
</html>
