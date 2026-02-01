package com.emp.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.emp.dao.EmployeeDao;
import com.emp.dao.TaskDao;
import com.emp.entity.Employee;
import com.emp.entity.Status;
import com.emp.entity.Task;

@WebServlet("/assinTask")
public class AssignTask extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int developerId = Integer.parseInt(req.getParameter("developerId"));
		int taskId = Integer.parseInt(req.getParameter("taskId"));

		// fetch both objects

		EmployeeDao employeeDao = new EmployeeDao();
		Employee employeeDb = employeeDao.findEmployeeById(developerId);

		TaskDao taskDao = new TaskDao();
		Task taskDb = taskDao.findTaskById(taskId);
		taskDb.setStatus(Status.ASSIGNED);

		// set the task to the employee

		// fetch old list of task for employee

		List<Task> taskList = employeeDb.getTaks();

		if (taskList == null) {
			taskList = new ArrayList<Task>();
		}

		// add curernt task

		taskList.add(taskDb);

		// set the the task employee

		employeeDb.setTaks(taskList);

		// update employee

		employeeDao.updateEmployee(employeeDb);

		taskDao.updateTask(taskDb);

		PrintWriter out = resp.getWriter();
		out.print("<h1>Task Assingned </h1>");

	}
}
