<%@page import="javax.persistence.metamodel.SetAttribute"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
     <% 
     String option = request.getParameter("developerOption");
     session.setAttribute("option", option);
     
     if(option.equals("name"))
     {
     %>
     <form action="UpdateDeveloper">
       ENTER NEW NAME : <input type="text" name="name" />
       <input type="submit" value="update name">
     </form>
     <% } else if(option.equals("email")){%>
      <form action="UpdateDeveloper">
       ENTER NEW EMAIL : <input type="text" name="email" />
       <input type="submit" value="update email">
     </form>
     <% } else if(option.equals("phoneNumber")) { %> 
      <form action="UpdateDeveloper">
       ENTER NEW NAME : <input type="text" name="phoneNumber"/>
       <input type="submit" value="update phoneNumber">
     </form>
     <% } %>
</body>
</html>