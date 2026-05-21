package com.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

@WebServlet("/save")
public class CreateRegistrationServlet extends HttpServlet {   
	private static final long serialVersionUID = 1L;
	
    public CreateRegistrationServlet() {
        super();
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	System.out.println("get");
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String name=request.getParameter("name");
		String email=request.getParameter("email");
	    String mobileno=request.getParameter("mobile");
	    
	    try {
	    	Class.forName("com.mysql.cj.jdbc.Driver");
	    	Connection con=DriverManager.getConnection("jdbc:mysql://127.0.1:3306/jan_15_db","root","MySql@123");
	    	Statement stmnt=con.createStatement();
	    	stmnt.executeUpdate("insert into employee values('"+name+"','"+email+"','"+mobileno+"')");
	    	con.close();
	    	
	    }catch(Exception ee){
	    	ee.printStackTrace();
	    }	    
}
}