package com.emp.controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.emp.dao.TaskDao;
import com.emp.entity.Status;
import com.emp.entity.Task;

@WebServlet("/createTask")
public class CreateTask extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String taskName = req.getParameter("task-name");
		int taskDuration = Integer.parseInt(req.getParameter("duration"));
		Task task = new Task();
		task.setDuration(taskDuration);
		task.setTaskName(taskName);

		// it will store like 0 ,1 ,2 not exact text created , assigned only number
		task.setStatus(Status.CREATED);
		TaskDao taskdao = new TaskDao();
		taskdao.saveTask(task);

		RequestDispatcher requestDispatcher = req.getRequestDispatcher("assignTask.html");
		requestDispatcher.include(req, resp);

	}
}
