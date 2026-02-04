<%@ page import="javas.Product" %>
<%@ page import="javas.ProductsDAO" %>
<%
    ProductsDAO pd = (ProductsDAO) application.getAttribute("products");
    Product p = pd.getById((String) request.getParameter("id"));

%>

<!DOCTYPE html>
<html>
<head>
    <%if (p != null) {%>
    <title><%=p.getName()%></title>
    <%}else {%>
    <title>ProductNotFound</title>
    <%}%>
</head>
<body>
<%if (p != null) {%>
<h1><%=p.getName()%></h1>
<img src = "store-images/<%=p.getImageFile()%>" width="200" height="200" alt="notfound"/>
<p>$<%=p.getPrice()%></p>
<form action="AddToCart" method="post">
    <input name="productID" type="hidden" value=<%=p.getProductId()%>>
<button type="submit">Add To Cart</button>
</form>
<%}else {%>
<h2>ProductNotFound</h2>
<%}%>


</body>
</html>