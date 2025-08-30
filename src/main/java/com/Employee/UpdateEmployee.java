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
import javax.servlet.http.HttpSession;
@WebServlet("/update")
public class UpdateEmployee extends HttpServlet{
@Override
protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	// TODO Auto-generated method stub
	HttpSession session =req.getSession();
	String option=(String) session.getAttribute("option");
	int id=Integer.parseInt(req.getParameter("empid"));
	String newname=req.getParameter("newName");
	String newEmail=req.getParameter("newEmail");
	String newPhno=req.getParameter("newPhoneNumber");
	try {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection connection =DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_management","root","root");
			PreparedStatement preparedStatement = null;
			
			if(option.equalsIgnoreCase("Name")) {
				String query="UPDATE employee SET name=? WHERE id=?";
				preparedStatement=connection.prepareStatement(query);
				preparedStatement.setString(1, newname);
				preparedStatement.setInt(2, id);
			}
			
			else if(option.equalsIgnoreCase("Email")) {
				String query="UPDATE employee SET email=? WHERE id=?";
				preparedStatement=connection.prepareStatement(query);
				preparedStatement.setString(1, newEmail);
				preparedStatement.setInt(2, id);
			}
			
			else if(option.equalsIgnoreCase("PhoneNumber")) {
				String query="UPDATE employee SET phonenumber=? WHERE id=?";
				preparedStatement=connection.prepareStatement(query);
				preparedStatement.setString(1, newPhno);
				preparedStatement.setInt(2, id);
			}
			preparedStatement.executeUpdate();
			PrintWriter writer=resp.getWriter();
			writer.print("<h1>Data updated</h1>");
	} catch (SQLException | ClassNotFoundException e ) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
}
}
