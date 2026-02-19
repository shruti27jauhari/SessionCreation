package com.tk.session;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/session")
public class SessionCreation extends HttpServlet{
	
		@Override
		protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
			String name = req.getParameter("name");
			if ("ADMIN".equals(name)) {
				
				HttpSession session = req.getSession();
				session.setAttribute("name", name);
				RequestDispatcher rd = req.getRequestDispatcher("/WEB-INF/About.jsp");
				rd.forward(req, resp);
			}
			else {
				PrintWriter out = resp.getWriter();
				out.println("<h1>Invalid User</h1>");
			}
		}

	}

