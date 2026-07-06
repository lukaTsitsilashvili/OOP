
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>

<html>
<head>
    <title>Welcome</title>
</head>
<body>
    <h1>Welcome</h1>
        <p>Please log in</p>
        <form action="LoginServlet" method="post">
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

        <a href="AccountCreationServlet" > Create New Account</a>
</body>
</html>
