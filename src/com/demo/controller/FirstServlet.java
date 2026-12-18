package com.demo.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import com.demo.dao.StudentDao;
import com.demo.model.Student;

@WebServlet("/req1")
@MultipartConfig(maxFileSize = 999999999, maxRequestSize = 999999999)
public class FirstServlet extends HttpServlet {

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		System.out.println("this is FirstServlet!!!");

		String b1 = req.getParameter("b1");
		if (b1.equalsIgnoreCase("add")) {
			int id = Integer.parseInt(req.getParameter("id"));
			String name = req.getParameter("name");
			String city = req.getParameter("city");
			double percentage = Double.parseDouble(req.getParameter("percentage"));
			Part p = req.getPart("image");

			Student s = new Student();

			if (name != null && city != null) {
				s.setId(id);
				s.setName(name);
				s.setCity(city);
				s.setPercentage(percentage);
				System.out.println(s);
				System.out.println("file sender name : " + p.getName());
				System.out.println("file name : " + p.getSubmittedFileName());
				System.out.println("file type : " + p.getContentType());
				System.out.println("file size : " + p.getSize());

				/*
				 * int check = new StudentDao().insertStudent(s); if (check != 0) {
				 * req.setAttribute("msg", "Student added successfully!!!"); } else {
				 * req.setAttribute("msg", "Student not added Successfully!!!"); }
				 */

			} else {

				req.setAttribute("msg", "Enter Student Data!!!");
			}
			req.getRequestDispatcher("index.jsp").forward(req, resp);

		} else if (b1.equalsIgnoreCase("delete")) {
			int id = Integer.parseInt(req.getParameter("id"));
			int check = new StudentDao().deleteStudentById(id);

			if (check != 0) {
				req.setAttribute("msg", "Student Deleted Successfully!!!");
			} else {
				req.setAttribute("msg", "Student not found");
			}
			req.getRequestDispatcher("index.jsp").forward(req, resp);
		} else if (b1.equalsIgnoreCase("display")) {
			int id = Integer.parseInt(req.getParameter("id"));
			Student s = new StudentDao().findStudentById(id);

			if (s == null) {
				req.setAttribute("msg", "Student not found");
				req.getRequestDispatcher("index.jsp").forward(req, resp);

			} else {
				req.setAttribute("student", s);
				req.getRequestDispatcher("showprofile.jsp").forward(req, resp);
			}

		} else if (b1.equalsIgnoreCase("update")) {
			int id = Integer.parseInt(req.getParameter("id"));
			String name = req.getParameter("name");
			String city = req.getParameter("city");
			double percentage = Double.parseDouble(req.getParameter("percentage"));

			Student s = new Student();

			s.setId(id);
			s.setName(name);
			s.setCity(city);
			s.setPercentage(percentage);

			req.setAttribute("msg", "Student updated successfully");
			req.getRequestDispatcher("index.jsp").forward(req, resp);
		}

	}
}
