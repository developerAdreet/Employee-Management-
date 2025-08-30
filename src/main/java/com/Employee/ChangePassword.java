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
import javax.servlet.http.HttpSession;

@WebServlet("/changePassword")
public class ChangePassword extends HttpServlet{
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	// TODO Auto-generated method stub
	String password =req.getParameter("newpassword");
	String email=req.getParameter("email");
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection connection =DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_management","root","root");
			String querry="UPDATE employee SET password=? where email=?";
			PreparedStatement preparedStatement= connection.prepareStatement(querry);
			
			
			preparedStatement.setString(1,password);
			
			preparedStatement.setString(2, email);

			PrintWriter printWriter=resp.getWriter();
			
			int rows = preparedStatement.executeUpdate();
			if(rows>0) {
				printWriter.print("<h1>LOGIN SUCCESS</h1>");
				RequestDispatcher requestDispatcher=req.getRequestDispatcher("login.html");
				requestDispatcher.include(req, resp);
			}
			else {
				printWriter.print("<h1>LOGIN FAILURE...PLEASE ENTER PROPER CREDENTIALS</h1>");
				RequestDispatcher requestDispatcher=req.getRequestDispatcher("takePassword.html");
				requestDispatcher.include(req, resp);
			}
			connection.close();
	} catch (SQLException | ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
}
