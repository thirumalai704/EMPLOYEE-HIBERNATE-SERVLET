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

@WebServlet("/addDeveloper")
public class AddDeveloper extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// read data from form

		String employeeName = req.getParameter("employee-name");
		String employeeEmail = req.getParameter("employee-email");
		String employeePassword = req.getParameter("employee-password");
		String employeePhoneNumber = req.getParameter("employee-phonenumber");
		String employeeSalary = req.getParameter("employee-salary");

		// conversing parsing
		long employeePhoneNumberLong = Long.parseLong(employeePhoneNumber);
		double employeeSalaryDouble = Double.parseDouble(employeeSalary);

		// set it to employee object
		Employee employee = new Employee();
		employee.setEmployeeName(employeeName);
		employee.setEmail(employeeEmail);
		employee.setPassword(employeePassword);
		employee.setPhoneNumber(employeePhoneNumberLong);
		employee.setSalary(employeeSalaryDouble);
		employee.setRole("developer");

		EmployeeDao employeeDao = new EmployeeDao();
		employeeDao.saveEmployee(employee);

		PrintWriter out = resp.getWriter();
		out.print("<h1>developer data stored</h1>");

	}
}
