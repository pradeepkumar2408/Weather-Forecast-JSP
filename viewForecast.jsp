<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<form action="MainServlet" method = "post">
		<p>Location : <input type ="text" value = "location"></p>
		<p>Date : <input type = "date" name = "date"></p>
		<input type ="submit" name ="operation" value ="viewForecast">
	</form>
</body>
</html>