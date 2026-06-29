package com.wipro.weather.service;

import java.sql.Date;
import java.util.ArrayList;

import com.wipro.weather.bean.WeatherBean;
import com.wipro.weather.dao.WeatherDAO;
import com.wipro.weather.util.InvalidInputException;

public class Administrator {
	
	public String addForecast(WeatherBean weatherBean) 
	throws InvalidInputException{
		
		if(weatherBean == null || weatherBean.getDate() ==null || weatherBean.getLocation() == null) {
			throw new InvalidInputException("INVALID INPUT");
		}
		if(weatherBean.getLocation().length() < 2) {
			return "INVALID LOCATION";
		}
		
		java.sql.Date currentDate = new java.sql.Date(System.currentTimeMillis());

		if (!weatherBean.getDate().after(currentDate)) {
		    return "INVALID DATE";
		}
		
		WeatherDAO weatherDAO = new WeatherDAO();
		
		if(weatherDAO.reportExists(weatherBean.getLocation(), weatherBean.getDate())) {
			return "ALREADY EXISTS";
		}
		else {
			String reportId = weatherDAO.generateReportID(weatherBean.getLocation(), weatherBean.getDate());
			
			weatherBean.setReportId(reportId);
			
			String result = weatherDAO.createForecast(weatherBean);
			
			return result;
		}
	}

	public ArrayList<WeatherBean> viewForecast(String location,Date date) {
		
		ArrayList<WeatherBean> list = new ArrayList<>();
		
		WeatherDAO weatherDAO = new WeatherDAO();
		
		list = weatherDAO.fetchForecast(location, date);
		
		return list;
	}

	
}
