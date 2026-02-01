package com.emp.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.emp.dao.EmployeeDao;
import com.emp.entity.Employee;
import com.emp.entity.Task;

@WebServlet("/login")
public class Login extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		// get the value
		String employeeEmail = req.getParameter("employee-email");
		String employeePassword = req.getParameter("employee-password");

		// verify
		EmployeeDao employeeDao = new EmployeeDao();
		Employee employeeData = employeeDao.findByEmailAndName(employeeEmail, employeePassword);
		PrintWriter out = resp.getWriter();
		if (employeeData != null) {
			out.print("<h1>login success</h1>");
			// validate role
			String role = employeeData.getRole();
			if (role.equals("manager")) {
				RequestDispatcher requestDispatcher = req.getRequestDispatcher("manager.html");
				requestDispatcher.include(req, resp);
			} else if (role.equals("developer")) {
				HttpSession session = req.getSession();
				int empId = employeeData.getEmployeeId();

				session.setAttribute("devId", empId);

				RequestDispatcher requestDispatcher = req.getRequestDispatcher("developer.html");
				requestDispatcher.include(req, resp);
			}

		} else {
			out.print("<h1>login failed</h1>");
		}
	}
}
