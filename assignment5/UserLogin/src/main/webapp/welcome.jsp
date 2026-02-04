<%--
  Created by IntelliJ IDEA.
  User: lukaloma
  Date: 06.06.2025
  Time: 15:20
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Welcome <%= request.getAttribute("userName")%></title>
</head>
<body>
<h1>Welcome <%= request.getAttribute("userName")%> </h1>
</body>
</html>
