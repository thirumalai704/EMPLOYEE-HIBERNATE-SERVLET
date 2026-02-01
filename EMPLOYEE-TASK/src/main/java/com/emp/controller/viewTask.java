package com.emp.controller;

import java.io.IOException;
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

@WebServlet("/viewtask")
public class viewTask extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		HttpSession session = req.getSession();
		int empId = (Integer) session.getAttribute("devId");

		EmployeeDao employeeDao = new EmployeeDao();
		Employee employee = employeeDao.findEmployeeById(empId);

		List<Task> taskList = employee.getTaks();
		session.setAttribute("taskList", taskList);

		if (taskList != null) {
			RequestDispatcher requestDispatcher = req.getRequestDispatcher("DisplayTask.jsp");
			requestDispatcher.forward(req, resp);
		}
	}
}
