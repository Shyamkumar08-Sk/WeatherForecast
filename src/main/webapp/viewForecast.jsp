<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Forecast</title>
</head>
<body>
	<form action="main" method="post">
		<input type="hidden" name="operation" value="viewForecast">
		<p> Location <input type="text" name="viewLocation" />
		</p>
		<p> Date <input type="date" name="viewDate" />
		</p>
		<p> <button type="submit">View Forecast</button>
		</p>
	</form>
</body>
</html>