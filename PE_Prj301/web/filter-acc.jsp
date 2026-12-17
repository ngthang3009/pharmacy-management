<%-- 
    Document   : search
    Created on : Apr 26, 2025, 8:59:02 AM
    Author     : Computing Fundamental - HCM Campus
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Filter account by status Page</title>
    </head>
    <body>
        <!--your code here-->
        <h2>Welcome to ${sessionScope.GENDER} ${sessionScope.USER.fullName} !</h2>
        <div>
            <a href="MainController?action=create">Create-acc</a>
            <a href="MainController?action=filter-acc">Filter-acc</a>
            <a href="MainController?action=logout">Logout</a>
        </div>

        <h2>Filter Accounts by Status</h2>
        <form action="MainController" method="post">
            <div>
                <input type="radio" name="status" value="inactive">Inactive accounts</input>
                <input type="radio" name="status" value="active">Active accounts</input>
                <input type="submit" name="action" value="Filter"/>
            </div>       
        </form>

        <c:if test="${sessionScope.LIST != null}">
            <table border="1">
                <tr>
                    <th>No.</th>
                    <th>UserID</th>
                    <th>Full name</th>
                    <th>Gender</th>
                    <th>Birth Day</th>
                    <th>Role</th>
                        <c:if test="${sessionScope.USER.roleID == 'QT'}">
                        <th></th>       
                        </c:if>

                </tr>
                <c:forEach var="i" varStatus="counter" items="${sessionScope.LIST}">
                    <tr>
                        <td>${counter.count}</td>
                        <td>${i.userID}</td>
                        <td>${i.fullName}</td>

                        <td>
                            <c:choose>
                                <c:when test="${i.gender == true}">Male</c:when>
                                <c:otherwise>Female</c:otherwise>
                            </c:choose>
                        </td>
                        <td>${i.birthDay}</td>
                        <td>
                            <c:choose>
                                <c:when test="${i.roleID == 'QT'}">Manager</c:when>
                                <c:otherwise>Member</c:otherwise>

                            </c:choose>

                        </td>
                        <c:if test="${sessionScope.USER.roleID == 'QT'}">
                            <td>
                                <c:choose>
                                    <c:when test="${i.active == true}">
                                        <a href="MainController?userID=${i.userID}">Ban</a>
                                    </c:when>
                                    <c:otherwise>
                                        <a href="MainController?userID=${i.userID}">Active</a>
                                    </c:otherwise>
                                </c:choose>
                            </td>
                        </c:if>

                    </tr>
                </c:forEach>
            </table>
        </c:if>
        <p style="color: red">${sessionScope.ERROR}</p>
    </body>
</html>
