
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>

<html>
<head>
    <title>Welcome <%= request.getParameter("name") %></title>
</head>
<body>
    <h1>Welcome <%= request.getParameter("name") %></h1>
</body>
</html>
