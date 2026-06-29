<form action="login" method="post">
    Username: <input type="text" name="username" /><br>
    Password: <input type="password" name="password" /><br>

    Remember Me <input type="checkbox" name="remember" /><br>

    <button type="submit">Login</button>
</form>

<% if ("true".equals(request.getParameter("error"))) { %>
    <p style="color:red">Invalid Credentials</p>
<% } %>
