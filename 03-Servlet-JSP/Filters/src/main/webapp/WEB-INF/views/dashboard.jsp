<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<html>
<head>
    <title>Dashboard</title>
</head>
<body>

<h1>Dashboard</h1>

<p>
    Welcome
    <strong>${sessionScope.user.username}</strong>
</p>

<p>
    Role:
    <strong>${sessionScope.user.role}</strong>
</p>

<c:if test="${sessionScope.user.role == 'ADMIN'}">
    <a href="admin">Go to Admin Page</a>
    <br><br>
</c:if>

<form action="logout" method="post">
    <button>Logout</button>
</form>

</body>
</html>
