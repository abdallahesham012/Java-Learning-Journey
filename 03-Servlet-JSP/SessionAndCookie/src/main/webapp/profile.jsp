<h2>User Profile</h2>

<p>Username: <%= session.getAttribute("username") %></p>
<p>Session ID: <%= request.getAttribute("sessionId") %></p>
<p>Creation Time: <%= request.getAttribute("creationTime") %></p>

<a href="dashboard">Back</a>
