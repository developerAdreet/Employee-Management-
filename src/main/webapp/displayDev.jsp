<%@page import="java.sql.ResultSet"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
ResultSet resultSet=(ResultSet)request.getAttribute("developerlist"); 
while(resultSet.next()){
	

%>

<h1>ID:<%=resultSet.getInt("id") %></h1>
<h1>NAME:<%=resultSet.getString("name") %></h1>
<h1>EMAIL:<%=resultSet.getString("email") %></h1>
<h1>PASSWORD:<%=resultSet.getString("password") %></h1>
<h1>SALARY:<%=resultSet.getDouble("salary") %></h1>
<h1>PHONENUMBER:<%=resultSet.getString("phonenumber") %></h1>
<h1>GENDER:<%=resultSet.getString("gender") %></h1>
<h1>ROLE:<%=resultSet.getString("role") %></h1>

<% 
}
%>
</body>
</html>