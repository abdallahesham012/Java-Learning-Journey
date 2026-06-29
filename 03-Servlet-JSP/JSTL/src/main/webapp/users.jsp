<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<html>
<head>
    <title>JSTL Task</title>
</head>
<body>

<h2>Welcome, <c:out value="${name}" />!</h2>

<!-- 1. if -->
<c:if test="${age >= 18}">
    <p>You are an adult.</p>
</c:if>

<!-- 2. choose / when / otherwise -->
<c:choose>
    <c:when test="${grade >= 90}">
        <p>Excellent</p>
    </c:when>
    <c:when test="${grade >= 70}">
        <p>Good</p>
    </c:when>
    <c:otherwise>
        <p>Failed</p>
    </c:otherwise>
</c:choose>

<!-- 3. forEach -->
<h3>Users List:</h3>
<ul>
    <c:forEach items="${users}" var="u">
        <li>${u}</li>
    </c:forEach>
</ul>

<!-- 4. Functions -->
<p>Username length: ${fn:length(username)}</p>
<p>Email contains '@gmail.com'? ${fn:contains(email, "@gmail.com")}</p>
<p>Username in uppercase: ${fn:toUpperCase(username)}</p>

<!-- 5. Formatting -->
<p>Current Date: <fmt:formatDate value="${now}" pattern="dd/MM/yyyy" /></p>
<p>Formatted Number: <fmt:formatNumber value="12345.678" maxFractionDigits="2" /></p>

</body>
</html>
