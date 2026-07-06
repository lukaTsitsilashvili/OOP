
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>

<html>
<head>
    <title>Create Account</title>
</head>
<body>
    <h1>The name <%= request.getParameter("name") %> is</h1>
    <h1>Already In Use</h1>
    <p>Please enter another name and password</p>
    <form action="AccountCreationServlet" method="post">
        <table>
            <tr>
                <td>User Name:</td>
                <td><input type ="text"  name ="name"/></td>
            </tr>

            <tr>
                <td>Password:</td>
                <td>
                    <input type="password" name="password"/>
                    <input type="submit" value="Login"/>
                </td>
            </tr>
        </table>
    </form>
</body>
</html>
