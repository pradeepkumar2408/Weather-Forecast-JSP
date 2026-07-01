<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<form action = "MainServlet" method = "post">
		<p>Location : <input type = "text" name = "location"></p>
		<p>Date : <input type = "date" name ="date"></p>
		<p>Humidity : <input type = "text" name = "humidity"></p>
		<p>Temperature : <input type = "text" name = "temperature"></p>
		<p>Wind : <input type = "text" name = "wind"></p>
		<p>Forecast : <input type = "text" name = "forecast"></p>
		<button type = "submit">Submit</button>
		<input type = "hidden" name = "operation" value = "newForecast">
	</form>
</body>
</html>