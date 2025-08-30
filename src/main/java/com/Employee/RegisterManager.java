package com.Employee;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/registerManager")
public class RegisterManager extends HttpServlet{
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	
	String id=req.getParameter("manager-id");
	String name=req.getParameter("manager-name");
	String email=req.getParameter("manager-email");
	String password=req.getParameter("manager-password");
	String salary=req.getParameter("manager-salary");
	String phoneNumber=req.getParameter("manager-phone-number");
	String gender=req.getParameter("manager-gender");
	
	int id1=Integer.parseInt(id);
	double salary1=Double.parseDouble(salary);
	
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection connection =DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_management","root","root");
			String querry="INSERT INTO employee VALUES(?, ?, ?, ?, ?, ?, ?, ?)";
			PreparedStatement preparedStatement= connection.prepareStatement(querry);
			preparedStatement.setInt(1, id1);
			preparedStatement.setString(2,name);
			preparedStatement.setString(3,email);
			preparedStatement.setString(4, password);
			preparedStatement.setDouble(5, salary1);
			preparedStatement.setString(6, phoneNumber);
			preparedStatement.setString(7, gender);
			preparedStatement.setString(8,"manager");
			preparedStatement.executeUpdate();
			connection.close();
			
			PrintWriter printWriter=resp.getWriter();
			printWriter.print("<h1>MANAGER REGISTERED SUCCESSFULLY</h1>");
			RequestDispatcher requestDistpatcher= req.getRequestDispatcher("login.html");
			requestDistpatcher.include(req, resp);
	} catch (SQLException | ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
}

