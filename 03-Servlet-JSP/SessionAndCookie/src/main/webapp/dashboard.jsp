<%
    String username = (String) session.getAttribute("username");
%>

<h2>Welcome, <%= username %></h2>
<p>Login Type: Session</p>

<a href="profile">Profile</a><br>
<a href="logout">Logout</a>
