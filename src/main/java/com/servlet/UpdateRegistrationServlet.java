package com.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/update")
public class UpdateRegistrationServlet extends HttpServlet{
	private static final long serialVersionUID =1L;
	
	public UpdateRegistrationServlet() {
		super();
	}
	
	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
		System.out.println("get");
		
	}
	
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
		String email=request.getParameter("email");
		String mobileno=request.getParameter("mobile");
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/jan_15_db","root","MySql@123");
			Statement stmnt=con.createStatement();
			stmnt.executeUpdate("update employee set mobileno='"+mobileno+"' where email='"+email+"'");
			con.close();
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
}