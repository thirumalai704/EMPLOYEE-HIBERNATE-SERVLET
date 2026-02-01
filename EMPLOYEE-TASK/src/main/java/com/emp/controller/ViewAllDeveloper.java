package com.emp.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.emp.dao.EmployeeDao;
import com.emp.entity.Employee;

@WebServlet("/viewAllDeveloper")
public class ViewAllDeveloper extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		EmployeeDao employeeDao = new EmployeeDao();
		List<Employee> empList = employeeDao.findAllEmployee();
		req.setAttribute("empList", empList);
		RequestDispatcher requestDispatcher = req.getRequestDispatcher("displayDeveloper.jsp");
		requestDispatcher.forward(req, resp);
	}
}
