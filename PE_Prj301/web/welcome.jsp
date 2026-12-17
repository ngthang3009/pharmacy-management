<%-- 
    Document   : welcome
    Created on : Apr 26, 2025, 8:58:34 AM
    Author     : Computing Fundamental - HCM Campus
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Welcome Page</title>
    </head>
    <body>
        <!--your code here-->
        <h2>Welcome to ${sessionScope.GENDER} ${sessionScope.USER.fullName} !</h2>
        <div>
            <a href="MainController?action=create">Create-acc</a>
            <a href="MainController?action=filter-acc">Filter-acc</a>
            <a href="MainController?action=logout">Logout</a>
        </div>
          
    </body>
</html>
