<%@ page import="Model.Product" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE>
<html>

<head>
    <title>Student score</title>
</head>

<body>

    <h1>Student Store</h1>
    <p>Items available:</p>


    <ul>

        <%
            List<Product> products = (List<Product>) request.getAttribute("productList");
            for (Product p : products) {
        %>

        <li>
            <a href="ShowProductsServlet?id=<%= p.getId() %>"><%= p.getName() %></a>
        </li>

        <% } %>
    </ul>


</body>

</html>