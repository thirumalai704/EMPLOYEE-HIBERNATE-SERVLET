package com.emp.controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.emp.dao.EmployeeDao;
import com.emp.dao.TaskDao;
import com.emp.entity.Employee;
import com.emp.entity.Status;
import com.emp.entity.Task;

@WebServlet("/changeTask")
public class StatusChange extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		int taskid = Integer.parseInt(req.getParameter("taskId"));

		TaskDao taskDao = new TaskDao();
		Task task = taskDao.findTaskById(taskid);
		task.setStatus(Status.COMPLETED);
		taskDao.updateTask(task);
		PrintWriter out = resp.getWriter();
		out.print("<h1>task update </h1>");

	}
}
