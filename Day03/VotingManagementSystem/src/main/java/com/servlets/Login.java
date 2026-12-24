package com.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import com.daos.UserDao;
import com.daos.UserDaoImpl;
import com.pojos.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class Login extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		processRequest(req, resp);
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		processRequest(req, resp);
	}

	protected void processRequest(HttpServletRequest req, HttpServletResponse resp)
			throws ServletException, IOException {
		String email = req.getParameter("email");
		String password = req.getParameter("password");

		try (UserDao userDao = new UserDaoImpl()) {
			User dbUser = userDao.findByEmail(email);
			if (dbUser != null && dbUser.getPassword().equals(password)) {
				// Login Successful
				System.out.println(" Login Successfull !!");

				String userName = dbUser.getFirstName() +"-"+ dbUser.getLastName();
				Cookie c = new Cookie("uname", userName);
				c.setMaxAge(600); // seconds
//				c.setMaxAge(-1); Temporary Cookie
				resp.addCookie(c);

				HttpSession session = req.getSession();
				session.setAttribute("user", dbUser);

				if (dbUser.getRole().equals("voter")) {
					// Go to CandidateList
					resp.sendRedirect("candidatelist");
				} else if (dbUser.getRole().equals("admin")) {
					// Show Results page
					resp.sendRedirect("result");
				} 

			}
			else {
				// This means the login failed
				loginFailed(resp);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	protected void loginFailed(HttpServletResponse resp) throws Exception {

		resp.setContentType("text/html");
		PrintWriter out = resp.getWriter();

		out.println("<html>");
		out.println("<head>");
		out.println("<title>Login Failed</title>");

		out.println("<style>");
		out.println("* { margin: 0; padding: 0; box-sizing: border-box; }");

		out.println("body {");
		out.println("font-family: Arial, sans-serif;");
		out.println("background: linear-gradient(135deg, #667eea, #764ba2);");
		out.println("min-height: 100vh;");
		out.println("display: flex;");
		out.println("justify-content: center;");
		out.println("align-items: center;");
		out.println("}");

		out.println(".container {");
		out.println("background: white;");
		out.println("width: 350px;");
		out.println("padding: 35px;");
		out.println("border-radius: 12px;");
		out.println("box-shadow: 0 8px 25px rgba(0,0,0,0.2);");
		out.println("text-align: center;");
		out.println("}");

		out.println("h2 { color: #dc2626; margin-bottom: 20px; }");

		out.println("a {");
		out.println("display: block;");
		out.println("padding: 12px;");
		out.println("background: #667eea;");
		out.println("color: white;");
		out.println("text-decoration: none;");
		out.println("border-radius: 6px;");
		out.println("font-weight: bold;");
		out.println("}");

		out.println("a:hover { background: #5268d8; }");
		out.println("</style>");

		out.println("</head>");
		out.println("<body>");

		out.println("<div class='container'>");
		out.println("<h2>Login Failed!</h2>");
		out.println("<p style='color:#777; margin-bottom:20px;'>Invalid email or password. Please try again.</p>");
		out.println("<a href='index.html'>Login Again</a>");
		out.println("</div>");

		out.println("</body>");
		out.println("</html>");

	}
}
