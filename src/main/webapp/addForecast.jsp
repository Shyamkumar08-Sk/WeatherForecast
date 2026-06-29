<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Forecast</title>
</head>
<body>
	<form action="main" method="post">
		<input type="hidden" name="operation" value="newForecast" />
		
		<p> Location <input type="text" name="addLocation" />
		</p>
		<p> Date <input type="date" name="addDate" />
		</p>
		<p> Humidity <input type="number" name="addHumidity" />
		</p>
		<p> Temperature <input type="number" name="addTemperature" />
		</p>
		<p> Wind <input type="text" name="addWind" />
		</p>
		<p> Forecast <input type="text" name="addForecast" />
		</p>
		<p> <button type="submit">Create Forecast</button>
		</p>
	</form>
</body>
</html>