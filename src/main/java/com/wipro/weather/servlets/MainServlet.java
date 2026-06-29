package com.wipro.weather.servlets;

import java.io.IOException;
import java.sql.Date;
import java.util.ArrayList;

import com.wipro.weather.bean.WeatherBean;
import com.wipro.weather.service.Administrator;
import com.wipro.weather.util.InvalidInputException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/main")

public class MainServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) 
			throws ServletException, IOException {
		
		try {
			
			String operation = request.getParameter("operation");
			
			if(operation.equals("newForecast")) {
				
				String addForecast = addForecast(request);
				
				if(addForecast.equals("FAIL") || addForecast.equals("INVALID LOCATION") || addForecast.equals("INVALID DATE")) {
					response.sendRedirect("error.html");
				}
				else {
					response.sendRedirect("success.html");
				}
				  
			}
			
			else if(operation.equals("viewForecast")) {
				
				ArrayList<WeatherBean> list = new ArrayList<>();
				
				list = viewForecast(request);
				
				if(list == null || list.isEmpty()) {
					request.setAttribute("message", "No matching records exists! Please try again!");
					
					RequestDispatcher rd = request.getRequestDispatcher("displayForecast.jsp");
					
					rd.forward(request, response);
				}else {
					request.setAttribute("viewSchedule", list);
					
					RequestDispatcher rd = request.getRequestDispatcher("displayForecast.jsp");
					
					rd.forward(request, response);
				}
			}
			
		}catch(Exception e) {
			e.printStackTrace();
		}
				
	}
	
	public String addForecast(HttpServletRequest request) throws InvalidInputException {
		
		WeatherBean weatherBean = new WeatherBean();
		
		String location = request.getParameter("addLocation");
		weatherBean.setLocation(location);
		
		Date date = java.sql.Date.valueOf(request.getParameter("addDate"));
		weatherBean.setDate(date);
		
		int humidity = Integer.parseInt(request.getParameter("addHumidity"));
		weatherBean.setHumidity(humidity);
		
		int temperature = Integer.parseInt(request.getParameter("addTemperature"));
		weatherBean.setTemperature(temperature);
		
		String wind = request.getParameter("addWind");
		weatherBean.setWind(wind);
		
		String forecast = request.getParameter("addForecast");
		weatherBean.setForecast(forecast);
		
		Administrator administrator = new Administrator();
		
		String result = administrator.addForecast(weatherBean);
		
		return result;
	}
	
	public ArrayList<WeatherBean> viewForecast(HttpServletRequest request) {
		
		WeatherBean weatherBean = new WeatherBean();
		
		String location = request.getParameter("viewLocation");
		weatherBean.setLocation(location);
		
		String dateStr = request.getParameter("viewDate");
		java.sql.Date date = java.sql.Date.valueOf(dateStr);
		weatherBean.setDate(date);
		
		ArrayList<WeatherBean> list = new ArrayList<>();
		
		Administrator ad = new Administrator();
		
		list = ad.viewForecast(location, date);
		
		return list;
	}


}
