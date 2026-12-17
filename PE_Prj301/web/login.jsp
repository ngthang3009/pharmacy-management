<%-- 
    Document   : login
    Created on : Apr 26, 2025, 8:58:20 AM
    Author     : Computing Fundamental - HCM Campus
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Login Page</title>
    </head>
    <body>
        <form action="MainController" method="post">
            <div>
                Enter username: <input type="text" name="username"/> 
            </div>
            <div>
                Enter password: <input type="password" name="password"/> 
            </div>
            <div>
                <input type="submit" name="action" value="Login"/>
                <input type="reset" name="action" value="Reset"/> 
            </div>
            <p style="color: red">${sessionScope.ERRORLOGIN}</p> 
        </form>
    </body>
</html>
