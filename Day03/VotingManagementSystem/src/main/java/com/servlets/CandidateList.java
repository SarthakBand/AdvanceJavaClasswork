package com.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

import com.daos.CandidateDao;
import com.daos.CandidateDaoImpl;
import com.pojos.Candidate;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/candidatelist")
public class CandidateList extends HttpServlet {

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
		List<Candidate> list = new ArrayList<>();
		try(CandidateDao candidateDao = new CandidateDaoImpl()){
			list = candidateDao.findAll();
		}
		catch (Exception e) {
			e.printStackTrace(); // Print Exception on Console
			throw new ServletException(e); // Send Exception to web container 
			// Display on response page
		}
		
		
		resp.setContentType("text/html");
		PrintWriter out = resp.getWriter();

		out.println("<html>");
		out.println("<head>");
		out.println("<title>Candidate List</title>");

		out.println("<style>");

		out.println("* { margin: 0; padding: 0; box-sizing: border-box; }");

		out.println("body {");
		out.println("font-family: Arial, sans-serif;");
		out.println("background: linear-gradient(135deg, #667eea, #764ba2);");
		out.println("min-height: 100vh;");
		out.println("display: flex;");
		out.println("justify-content: center;");
		out.println("align-items: center;");
		out.println("padding: 30px;");
		out.println("}");

		out.println(".container {");
		out.println("background: white;");
		out.println("width: 450px;");
		out.println("padding: 35px;");
		out.println("border-radius: 12px;");
		out.println("box-shadow: 0 8px 25px rgba(0,0,0,0.2);");
		out.println("}");

		out.println(".welcome {");
		out.println("color: #667eea;");
		out.println("margin-bottom: 25px;");
		out.println("padding-bottom: 15px;");
		out.println("border-bottom: 1px solid #ddd;");
		out.println("}");

		out.println("h2 {");
		out.println("text-align: center;");
		out.println("color: #333;");
		out.println("margin-bottom: 25px;");
		out.println("}");

		out.println(".candidate {");
		out.println("padding: 12px;");
		out.println("margin-bottom: 10px;");
		out.println("background: #f5f6ff;");
		out.println("border: 1px solid #e0e3ff;");
		out.println("border-radius: 6px;");
		out.println("color: #333;");
		out.println("}");

		out.println("input[type='radio'] {");
		out.println("margin-right: 10px;");
		out.println("accent-color: #667eea;");
		out.println("}");

		out.println("input[type='submit'] {");
		out.println("width: 100%;");
		out.println("padding: 12px;");
		out.println("background: #667eea;");
		out.println("color: white;");
		out.println("border: none;");
		out.println("border-radius: 6px;");
		out.println("font-size: 16px;");
		out.println("font-weight: bold;");
		out.println("cursor: pointer;");
		out.println("margin-top: 15px;");
		out.println("}");

		out.println("input[type='submit']:hover {");
		out.println("background: #5268d8;");
		out.println("}");

		out.println("</style>");
		out.println("</head>");
		out.println("<body>");

		out.println("<div class='container'>");

		String userName = "";
		Cookie[] arr = req.getCookies();

		if (arr != null) {
			for (Cookie c : arr) {
				if (c.getName().equals("uname")) {
					userName = c.getValue();
				}
			}
		}

		out.println("<h3 class='welcome'>Hello, " + userName + "</h3>");

		out.println("<h2>Candidates</h2>");

		out.println("<form method='post' action='vote'>");

		for (Candidate cand : list) {

			out.printf("<div class='candidate'><input type='radio' name='candidate' value='%d'/> %s (%s)</div>\n",
					cand.getId(), cand.getName(), cand.getParty());
		}

		out.println("<input type='submit' value='Vote'/>");

		out.println("</form>");

		out.println("</div>");

		out.println("</body>");
		out.println("</html>");

	}
}
