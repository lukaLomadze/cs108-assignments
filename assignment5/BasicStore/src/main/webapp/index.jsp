<%@ page import="javas.ProductsDAO" %>
<%@ page import="java.util.List" %>
<%@ page import="javas.Product" %>

<!DOCTYPE html>
<html>
<head>
<title>Student Store</title>
</head>
<body>
<h1>Student Store</h1>
<p>Items available:</p>
<ul>
    <%
        ProductsDAO pd = (ProductsDAO) application.getAttribute("products");
        List<Product> products = pd.getAll();
        for (Product p : products) {
    %>
    <li>
        <a href = "showProduct.jsp?id=<%=p.getProductId()%>">
        <%= p.getName()%>
        </a>
    </li>
    <% } %>
</ul>


</body>
</html>