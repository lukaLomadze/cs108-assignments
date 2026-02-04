<!DOCTYPE html>
<html>
<head>

    <%String title = (String) request.getAttribute("title");
        if(title == null){%>
    <title>Welcome</title>
    <%}else{%>
    <title><%= title%></title>
    <%}%>

</head>
<body>


<%String txt = (String) request.getAttribute("headerText");
    if(txt == null){%>
<h1>Welcome to Homework 5</h1>
<%}else{%>
<h1><%= txt%></h1>
<%}%>

<%String ptxt = (String) request.getAttribute("pText");
    if(ptxt == null){%>
<p>Please log in.</p>
<%}else{%>
<p><%= ptxt%></p>
<%}%>

<form action="loginServlet" method="post">
    <label for="username">User Name:</label>
    <input type="text" id="username" name="username" />
    <br/><br/>
    <label for="password">Password:</label>
    <input type="password" id="password" name="password" />
    <button type="submit">Login</button>
</form>

<br/>
<a href="createAccount.jsp">Create New Account</a>
</body>
</html>



