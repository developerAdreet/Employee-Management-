package com.Employee;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/verifyEmail")
public class EmailVerification extends HttpServlet{
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	// TODO Auto-generated method stub
	String email=req.getParameter("email");
	
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection connection =DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_management","root","root");
			String querry="SELECT * FROM employee WHERE email=?";
			PreparedStatement preparedStatement= connection.prepareStatement(querry);
			
			preparedStatement.setString(1,email);
			
			
			ResultSet resultset=preparedStatement.executeQuery();
			PrintWriter printWriter=resp.getWriter();
			if(resultset.next()) {
				printWriter.print("<h1>Email verified successfully</h1>");
				RequestDispatcher requestDispatcher=req.getRequestDispatcher("takePassword.html");
				requestDispatcher.forward(req, resp);
			}
			else {
				printWriter.print("<h1>invalid email id..login first</h1>");
				RequestDispatcher requestDispatcher=req.getRequestDispatcher("takeEmail.html");
				requestDispatcher.include(req, resp);
			}
			connection.close();
	} catch (SQLException | ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
}
