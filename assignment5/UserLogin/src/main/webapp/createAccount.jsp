<%--
  Created by IntelliJ IDEA.
  User: lukaloma
  Date: 05.06.2025
  Time: 16:29
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Create Account</title>
</head>
<body>
<%String txt = (String) request.getAttribute("headerText");
if(txt == null){%>
<h1>Create New Account</h1>
<%}else{%>
<h1><%= txt%></h1>
<%}%>

<%String ptxt = (String) request.getAttribute("pText");
if(ptxt == null){%>
<p>Please enter proposed name and password.</p>
<%}else{%>
<p><%= ptxt%></p>
<%}%>



<form action="createAccount" method="post">
    <label for="username">User Name:</label>
    <input type="text" id="username" name="username" />
    <br/><br/>
    <label for="password">Password:</label>
    <input type="password" id="password" name="password" />
    <button type="submit">Login</button>
</form>


</body>
</html>


