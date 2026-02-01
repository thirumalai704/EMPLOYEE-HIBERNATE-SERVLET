package com.emp.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.emp.dao.EmployeeDao;
import com.emp.entity.Employee;

@WebServlet("/UpdateDeveloper")
public class UpdateDeveloper extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		HttpSession session = req.getSession();
		String option = (String) session.getAttribute("option");
		int empId = (Integer) session.getAttribute("devId");

		EmployeeDao employeeDao = new EmployeeDao();
		Employee employee = employeeDao.findEmployeeById(empId);

		if (option.equals("name")) {
			String name = req.getParameter("name");
			employee.setEmployeeName(name);
			employeeDao.updateEmployee(employee);
		} else if (option.equals("email")) {

			String email = req.getParameter("email");
			employee.setEmail(email);
			employeeDao.updateEmployee(employee);
		} else if (option.equals("phoneNumber")) {
			long phoneNumber = Long.parseLong(req.getParameter("phoneNumber"));
			employee.setPhoneNumber(phoneNumber);
			employeeDao.updateEmployee(employee);
		}

		PrintWriter out = resp.getWriter();
		out.print("<h1>Data Updated </h1>");

	}
}
