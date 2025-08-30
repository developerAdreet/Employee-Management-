package com.Employee;

import java.io.IOException;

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

@WebServlet("/viewDevelopers")
public class DisplayAllDevelopers extends HttpServlet{
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	// TODO Auto-generated method stub
	
	try {
	Class.forName("com.mysql.cj.jdbc.Driver");
	Connection connection =DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_management","root","root");
		String querry="SELECT * FROM employee WHERE role=?";
		PreparedStatement preparedStatement= connection.prepareStatement(querry);
	
		preparedStatement.setString(1,"developer");
		ResultSet resultSet=preparedStatement.executeQuery();
		
		req.setAttribute("developerlist", resultSet);
		
		RequestDispatcher requestDistpatcher= req.getRequestDispatcher("displayDev.jsp");
		requestDistpatcher.include(req, resp);
} catch (SQLException | ClassNotFoundException e ) {
	// TODO Auto-generated catch block
	e.printStackTrace();
}
}
}
