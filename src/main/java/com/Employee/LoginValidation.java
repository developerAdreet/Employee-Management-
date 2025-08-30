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
@WebServlet("/login")
public class LoginValidation extends HttpServlet{
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	// TODO Auto-generated method stub
	
	
	String email=req.getParameter("email");
	String password=req.getParameter("password");
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection connection =DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_management","root","root");
			String querry="SELECT * FROM employee WHERE email=? and password=?";
			PreparedStatement preparedStatement= connection.prepareStatement(querry);
			
			preparedStatement.setString(1,email);
			preparedStatement.setString(2, password);
			
			ResultSet resultset=preparedStatement.executeQuery();
			PrintWriter printWriter=resp.getWriter();
			if(resultset.next()) {
				printWriter.print("<h1>LOGIN SUCCESS</h1>");
				if(resultset.getString("role").equals("manager")) {
					RequestDispatcher requestDispatcher= req.getRequestDispatcher("manageroptions.html");
					requestDispatcher.include(req, resp);
				}
				else if(resultset.getString("role").equals("developer")) {
					RequestDispatcher requestDispatcher= req.getRequestDispatcher("devoptions.html");
					requestDispatcher.include(req, resp);
				}
			}
			else {
				printWriter.print("<h1>LOGIN FAILURE...PLEASE ENTER PROPER CREDENTIALS</h1>");
				RequestDispatcher requestDispatcher=req.getRequestDispatcher("login.html");
				requestDispatcher.include(req, resp);
			}
			connection.close();
	} catch (SQLException | ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
}
