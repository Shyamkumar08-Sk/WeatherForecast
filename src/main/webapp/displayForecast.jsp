<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
	<%@ page import="java.util.ArrayList,com.wipro.weather.bean.WeatherBean"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Display Forecast</title>
</head>
<body>
	<%
	ArrayList<WeatherBean> list = (ArrayList<WeatherBean>) request.getAttribute("viewSchedule");

	if (list != null && !list.isEmpty()) {
	%>

	<table border="1">
		<tr>
			<th>Report ID</th>
			<th>Location</th>
			<th>Date</th>
			<th>Humidity</th>
			<th>Temperature</th>
			<th>Wind</th>
			<th>Forecast</th>
		</tr>

		<%
		for (WeatherBean wb : list) {
		%>
		<tr>
			<td><%=wb.getReportId()%></td>
			<td><%=wb.getLocation()%></td>
			<td><%=wb.getDate()%></td>
			<td><%=wb.getHumidity()%></td>
			<td><%=wb.getTemperature()%></td>
			<td><%=wb.getWind() %></td>
			<td><%=wb.getForecast() %></td>
		</tr>

		<%
		}
		%>
	</table>
	<%
	} else {
	%>

	<h1><%= request.getAttribute("message") %></h1>

	<%
	}
	%>
</body>
</html>