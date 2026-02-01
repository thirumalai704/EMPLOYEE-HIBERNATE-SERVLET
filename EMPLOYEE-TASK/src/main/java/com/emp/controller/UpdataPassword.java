package com.emp.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.emp.dao.EmployeeDao;
import com.emp.entity.Employee;

@WebServlet("/updataPassword")
public class UpdataPassword extends HttpServlet {

	@Override

	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		HttpSession httpSession = req.getSession();
		String employeeEmail = (String) httpSession.getAttribute("email");
		String employeePassword = req.getParameter("employee-password");

		EmployeeDao employeeDao = new EmployeeDao();

		Employee db = employeeDao.findByEmail(employeeEmail);
		db.setPassword(employeePassword);
		employeeDao.updateEmployee(db);

		PrintWriter printWriter = resp.getWriter();

		printWriter.print("<h1>Updated password </h1>");

		RequestDispatcher requestDispatcher = req.getRequestDispatcher("login.html");
		requestDispatcher.include(req, resp);
	}
}
