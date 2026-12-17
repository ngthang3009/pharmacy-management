<%-- 
    Document   : update
    Created on : Apr 26, 2025, 8:59:02 AM
    Author     : Computing Fundamental - HCM Campus
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Create account Page</title>
    </head>
    <body>
        <h2>Welcome to ${sessionScope.GENDER} ${sessionScope.USER.fullName} !</h2>
        <div>
            <a href="MainController?action=create">Create-acc</a>
            <a href="MainController?action=filter-acc">Filter-acc</a>
            <a href="MainController?action=logout">Logout</a>
        </div>
        
        <h2>Create a new user account</h2>
        <form action="MainController" method="post">
            <div> 
               UserID:  <input type="text" name="userID"  required="true"/>
               <span>${requestScope.ERRORCREATE.getUserIDErr()}</span>
            </div>
            <div> 
               Password:  <input type="password" name="password"  required="true"/>
                <span>${requestScope.ERRORCREATE.getPasswordErr()}</span>
            </div>
            <div> 
               Full name:  <input type="text" name="fullName"  required="true"/>
                <span>${requestScope.ERRORCREATE.getFullNameErr()}</span>
            </div>
              <div> 
                  <label>Gender</label>
                  <input type="radio" name="gender" value="male">Male</input>
                  <input type="radio" name="gender" value="female">Female </input>
                   <span>${requestScope.ERRORCREATE.isGenderErr()}</span>
            </div>
              <div> 
                  Birth day:  <input type="text" name="birthday" required="true"/>
                   <span>${requestScope.ERRORCREATE.getBirthDayErr()}</span>
            </div>
             <div> 
                 <label>RoleID</label>
                 <input type="radio" name="role" value="member">Member</input>
                 <input type="radio" name="role" value="manager">manager</input>
                  <span>${requestScope.ERRORCREATE.getRoleIDErr()}</span>
            </div>
             <div> 
                 <input type="submit" name="action" value="Create"/>
            </div>

        </form>
    </body>
</html>
