package com.emp.controller;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.emp.dao.EmployeeDao;
import com.emp.entity.Employee;

@WebServlet("/verifyEmail")
public class VerifyEmail extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String email = req.getParameter("employee-email");
		EmployeeDao employeeDao = new EmployeeDao();
		Employee employeeDb = employeeDao.findByEmail(email);
		PrintWriter out = resp.getWriter();
		if (employeeDb != null) {
			out.print("<h1>Email verified</h1>");

			// storing email in session object
			HttpSession httpSession = req.getSession();
			httpSession.setAttribute("email", email);

			RequestDispatcher requestDispatcher = req.getRequestDispatcher("updataPassword.html");
			requestDispatcher.include(req, resp);
		} else {
			out.print("<h1>Email not verified</h1>");
		}
	}
}
