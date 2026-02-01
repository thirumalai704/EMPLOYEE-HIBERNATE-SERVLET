package com.emp.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.emp.dao.EmployeeDao;
import com.emp.entity.Employee;

@WebServlet("/delete")
public class DeleteDeveloper extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int developerId = Integer.parseInt(req.getParameter("developer-id"));
		EmployeeDao employeeDao = new EmployeeDao();
		Employee employee = new Employee();
		employee = employeeDao.findEmployeeById(developerId);
		employeeDao.deleteEmployee(employee);

		PrintWriter out = resp.getWriter();
		out.print("<h1>Deleted Successfully</h1>");
	}
}
