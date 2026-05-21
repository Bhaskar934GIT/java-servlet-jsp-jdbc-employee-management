package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/fetch")
public class FetchRegistrationServlet extends HttpServlet{
	
	private static final long serialversionUID=1L;

	public FetchRegistrationServlet() {
		super();
	}
	protected void doGet(HttpServletRequest resuest, HttpServletResponse response) throws ServletException, IOException{
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		try {
		out.print("<table border='1'>");
		out.print("<tr>");
		out.print("<th>");
		out.print("Name");
		out.print("</th>");
		out.print("<th>");
		out.print("email");
		out.print("</th>");
		out.print("<th>");
		out.print("mobile");
		out.print("</th>");
		out.print("</tr>");
		Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/jan_15_db","root","MySql@123");
			Statement stmnt=con.createStatement();
			ResultSet result=stmnt.executeQuery("select * from employee");
			while(result.next()) {
				out.print("<tr>");
				out.print("<td>");
				out.print(result.getString(1));
				out.print("</td>");
				out.print("<td>");
				out.print(result.getString(2));
				out.print("</td>");
				out.print("<td>");
				out.print(result.getString(3));
				out.print("</td>");
				out.print("</tr>");
			}

			out.print("</table>");
		}catch(Exception e) {
			e.printStackTrace();
		}	
	}	
	protected void doPost(HttpServletRequest request,HttpServletResponse response) throws ServletException, IOException{
	}
}