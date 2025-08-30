package com.Employee;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;


import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/deleteDeveloper")
public class DeleteDeveloper extends HttpServlet{
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	// TODO Auto-generated method stub
	String email=req.getParameter("devemail");
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection connection =DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_management","root","root");
			String querry="DELETE FROM employee WHERE email=?";
			PreparedStatement preparedStatement= connection.prepareStatement(querry);
		
			preparedStatement.setString(1,email);
			
			PrintWriter printWriter=resp.getWriter();
			int rows = preparedStatement.executeUpdate();
			
			if(rows>0) {
				printWriter.print("<h1>DEVELOPER DELETED SUCCESSFULLY!</h1>");
			}
			else {
				printWriter.print("<h1>NO DEVELOPER WITH THE GIVEN EMAIL WAS FOUND!</h1>");
			}
	} catch (SQLException | ClassNotFoundException e ) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
}
