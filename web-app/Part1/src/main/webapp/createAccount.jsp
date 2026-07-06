
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>

<html>
<head>
    <title>Create Account</title>
</head>
<body>
    <h1>Create New Account</h1>
    <p>Please enter proposed name and Password</p>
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
