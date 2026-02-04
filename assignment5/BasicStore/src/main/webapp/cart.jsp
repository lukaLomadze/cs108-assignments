<%@ page import="javas.Cart" %>
<%@ page import="javas.ProductsDAO" %>
<%@ page import="javas.Product" %>
<%@ page import="java.util.HashMap" %>
<%@ page import="java.util.Map" %><%--
  Created by IntelliJ IDEA.
  User: lukaloma
  Date: 07.06.2025
  Time: 05:49
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
  <title>Shopping Cart</title>
</head>
<body>
<h1>Shopping Cart</h1>
<form action="updateCart" method="post">
<ul>

  <%
    Cart c = (Cart) request.getAttribute("cart");
    ProductsDAO pd = (ProductsDAO) request.getAttribute("products");
    Map<String,Integer> products = c.getProducts();
    double total =0.0;
    for(String id : products.keySet()){
      Product p = pd.getById(id);
      total+= p.getPrice() * products.get(id);
  %>
  <li><label>
    <input type="text" name="<%= p.getProductId() %>" value="<%= products.get(id) %>"/>
  </label>
    <p><%= p.getName() %> , $<%= p.getPrice() %></p>
  </li>
    <%}%>
</ul>
<h3>Total: $ <%=String.format("%.2f",total)%></h3>

  <button type="submit">Update Cart</button>
</form>
<a href="index.jsp">Continue Shopping</a>

</body>
</html>
