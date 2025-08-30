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
String option=request.getParameter("updateOption");
session.setAttribute("option", option);
if(option.equalsIgnoreCase("Name")){
	

%>
<form action="update">
Enter New Name:<input type="text" name="newName"><br><br>
Enter Id:<input type="text" name="empid"><br><br>
<input type="submit" value="update">
</form>

<%}
else if(option.equalsIgnoreCase("Email")){
%>

<form action="update">
Enter New Email:<input type="text" name="newEmail"><br><br>
Enter Id:<input type="text" name="empid"><br><br>
<input type="submit" value="update">
</form>
<%}
else if(option.equalsIgnoreCase("PhoneNumber")){
	

%>
<form action="update"> 
Enter New PhoneNumber:<input type="text" name="newPhoneNumber"><br><br>
Enter Id:<input type="text" name="empid"><br><br>
<input type="submit" value="update">
</form>
<%
}
%>
</body>
</html>