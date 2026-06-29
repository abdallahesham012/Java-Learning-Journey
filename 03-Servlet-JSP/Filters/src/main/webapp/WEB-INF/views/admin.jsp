<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<html>
<head>
    <title>Admin</title>
</head>
<body>

<h1>Admin Page</h1>
<p>Only ADMIN users can see this page</p>

This video for you<br>

<!--<iframe width="560" height="315" src="https://www.youtube.com/embed/cpP-fCo8Dn4?si=zpsn1kzlaTg249od" title="YouTube video player" frameborder="0" allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share" referrerpolicy="strict-origin-when-cross-origin" allowfullscreen></iframe-->

<div style="max-width:700px; margin:auto;">
    <iframe
        style="width:100%; aspect-ratio:16/9;"
        src="https://www.youtube.com/embed/cpP-fCo8Dn4?rel=0"
        title="Admin Tutorial Video"
        loading="lazy"
        frameborder="0"
        allow="encrypted-media; picture-in-picture"
        allowfullscreen>
    </iframe>
</div>

<a href="dashboard">Back to Dashboard</a>
<br><br>
<form action="logout" method="post">
<button>Logout</button>
</form>

</body>
</html>
