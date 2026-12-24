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

@WebServlet("/result")
public class Result extends HttpServlet {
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
		try (CandidateDao candidateDao = new CandidateDaoImpl()) {
			list = candidateDao.findAll();
		} catch (Exception e) {
			e.printStackTrace();
		}

		PrintWriter out = resp.getWriter();
		resp.setContentType("text/html");

		out.println("<html>");
		out.println("<head>");
		out.println("<title>Result</title>");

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
		out.println("width: 750px;");
		out.println("max-width: 100%;");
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
		out.println("margin-bottom: 20px;");
		out.println("}");

		out.println("table {");
		out.println("width: 100%;");
		out.println("border-collapse: collapse;");
		out.println("margin-top: 20px;");
		out.println("margin-bottom: 20px;");
		out.println("}");

		out.println("th {");
		out.println("background: #667eea;");
		out.println("color: white;");
		out.println("padding: 13px;");
		out.println("text-align: center;");
		out.println("}");

		out.println("td {");
		out.println("padding: 12px;");
		out.println("text-align: center;");
		out.println("border-bottom: 1px solid #ddd;");
		out.println("color: #333;");
		out.println("}");

		out.println("tr:nth-child(even) {");
		out.println("background: #f5f6ff;");
		out.println("}");

		out.println("tr:hover {");
		out.println("background: #e9ecff;");
		out.println("}");

		out.println(".delete-icon {");
		out.println("width: 25px;");
		out.println("height: 25px;");
		out.println("}");

		out.println(".message {");
		out.println("color: #5268d8;");
		out.println("font-weight: bold;");
		out.println("margin: 15px 0;");
		out.println("}");

		out.println(".actions {");
		out.println("display: flex;");
		out.println("justify-content: center;");
		out.println("gap: 15px;");
		out.println("margin-top: 25px;");
		out.println("}");

		out.println(".actions a {");
		out.println("background: #667eea;");
		out.println("color: white;");
		out.println("text-decoration: none;");
		out.println("padding: 12px 20px;");
		out.println("border-radius: 6px;");
		out.println("font-weight: bold;");
		out.println("}");

		out.println(".actions a:hover {");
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

		out.println("<h2 class='welcome'>Hello, " + userName + "</h2>");

		out.println("<h2>Result</h2>");

		out.println("<table>");

		out.println("<thead>");
		out.println("<tr>");
		out.println("<th>Id</th>");
		out.println("<th>Name</th>");
		out.println("<th>Party</th>");
		out.println("<th>Votes</th>");
		out.println("<th>Action</th>");
		out.println("</tr>");
		out.println("</thead>");

		for (Candidate cand : list) {

			out.println("<tr>");

			out.printf("<td>%d</td>\n", cand.getId());
			out.printf("<td>%s</td>\n", cand.getName());
			out.printf("<td>%s</td>\n", cand.getParty());
			out.printf("<td>%d</td>\n", cand.getVotes());

			out.println("<td>");

			out.printf(
					"<a href='delcand?candid=%d'><img class='delete-icon' src='images/delete.png' alt='Delete'></a>\n",
					cand.getId());

			out.println("</td>");
			out.println("</tr>");
		}

		out.println("</table>");

		String msg = (String) req.getAttribute("msg");

		if (msg != null) {
			out.println("<div class='message'>" + msg + "</div>");
		}

		out.println("<div class='actions'>");
		out.println("<a href='announce.html'>Announcement</a>");
		out.println("<a href='logout'>Sign Out</a>");
		out.println("</div>");

		out.println("</div>");

		out.println("</body>");
		out.println("</html>");

	}
}
