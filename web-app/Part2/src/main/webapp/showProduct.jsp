<%@ page import="Model.Product" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>


<html>

<head>
    <%  Product p = (Product) request.getAttribute("product");%>
    <title><%= p.getName() %></title>
</head>


<body>
    <h1><%= p.getName() %></h1>

    <img src="store-images/<%= p.getImageUrl() %>" alt="<%= p.getName() %>"/>
    <p>$<%= p.getPrice() %></p>


    <form action="ShoppingCartServlet" method="post">
        <input type="hidden" name="action" value="add"/>
        <input type="hidden" name="productId" value="<%= p.getId() %>"/>
        <input type="submit" value="Add to Cart"/>
    </form>


</body>
</html>
