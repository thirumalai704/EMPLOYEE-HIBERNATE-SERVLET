<%@page import="com.emp.entity.Task"%>
<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
     <%  List<Task> list =  (List<Task>)session.getAttribute("taskList"); %>
     <%  if(list != null && !(list.isEmpty()) ) { for(Task task : list) { %>
     <h1> task id <%= task.getTaskId()  %></h1>
     <h1>task name<%= task.getTaskName() %></h1>
     <h1>duration<%= task.getDuration() %></h1>
     <h1><%= task.getStatus()  %></h1>
     <% } }else { %>
     <h1>Task not Assigned</h1>
     <%} %>
</body>
</html>