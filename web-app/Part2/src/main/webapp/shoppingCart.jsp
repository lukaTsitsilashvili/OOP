<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="Model.Product, Model.ProductCatalog, Model.ShoppingCart, java.util.Map" %>

<!DOCTYPE html>
<html>


<head>
    <title>Shopping Cart</title>
</head>

<body>


<h1>Shopping Cart</h1>

    <%
        ShoppingCart cart = (ShoppingCart) request.getAttribute("cart");
        ProductCatalog catalog = (ProductCatalog) request.getAttribute("productCatalog");
    %>

<form action="ShoppingCartServlet" method="post">
    <input type="hidden" name="action" value="update"/>
    <ul>

        <%
            double total = cart.getTotalPrice(catalog);
            for (Map.Entry<String, Integer> a : cart.getItems().entrySet()) {
                Product p = catalog.getProduct(a.getKey());
        %>

        <li>
            <input type="text" name="number_<%= p.getId() %>" value="<%= a.getValue() %>"/>
            <%= p.getName() %>, <%= p.getPrice() %>
        </li>
        <% } %>
    </ul>

    <p>Total: $<%= String.format("%.2f", total) %> <input type="submit" value="Update Cart"/></p>
</form>


<a href="HomePageServlet">Continue Shopping</a>

</body>
</html>