<%@page import="com.emp.entity.Task"%>
<%@page import="com.emp.entity.Employee"%>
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
	<% List<Employee> empList = (List<Employee>)request.getAttribute("empList");
      for(Employee employee : empList)
      {
   %>
   <h2>
		<%=
    employee.getEmployeeId() 
   %>
	</h2>
	<h2>
		<%= 
    employee.getEmail() 
   %>
	</h2>
	<h2>
		<%= 
    employee.getEmployeeName() 
   %>
	</h2>
	<h2>
		<%= 
    employee.getPhoneNumber() 
   %>
	</h2>
	
	<h2>
		<%= 
    employee.getSalary() 
   %>
	</h2>
	<%
	List<Task> taskList = employee.getTaks();
	if(taskList != null)
	{
		for(Task task : taskList)
		{
	%>
	<h1><%= task.getTaskId()  %></h1>
	<h1><%= task.getDuration()  %></h1>
	<h1><%= task.getTaskName()  %></h1>
	<%	   
	   }
	  }
	}
	%>

</body>
</html>