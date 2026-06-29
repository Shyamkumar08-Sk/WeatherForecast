package com.wipro.weather.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;

import com.wipro.weather.bean.WeatherBean;
import com.wipro.weather.util.DBUtil;

public class WeatherDAO {

	private Connection con = null;

	public String createForecast(WeatherBean weatherBean) {

		try {
			con = DBUtil.getDBConnection();

			PreparedStatement ps = con.prepareStatement("INSERT INTO WEATHER_TB VALUES(?,?,?,?,?,?,?)");
			ps.setString(1, weatherBean.getReportId());
			ps.setString(2, weatherBean.getLocation());
			ps.setDate(3, weatherBean.getDate());
			ps.setInt(4, weatherBean.getHumidity());
			ps.setInt(5, weatherBean.getTemperature());
			ps.setString(6, weatherBean.getWind());
			ps.setString(7, weatherBean.getForecast());

			int res = ps.executeUpdate();

			if (res >= 1) {
				return weatherBean.getReportId();
			}

		} catch (Exception e) {
			e.printStackTrace();
			return "FAIL";
		}
		return "FAIL";
	}

	public ArrayList<WeatherBean> fetchForecast(String location, Date date) {

		try {
			con = DBUtil.getDBConnection();
			PreparedStatement ps = con.prepareStatement("SELECT * FROM WEATHER_TB WHERE LOCATION = ? AND R_DATE = ?");

			ps.setString(1, location);
			ps.setDate(2, date);

			ResultSet rs = ps.executeQuery();

			ArrayList<WeatherBean> list = new ArrayList<>();

			while (rs.next()) {
				WeatherBean _weatherBean = new WeatherBean();

				_weatherBean.setReportId(rs.getString(1));
				_weatherBean.setLocation(rs.getString(2));
				_weatherBean.setDate(rs.getDate(3));
				_weatherBean.setHumidity(rs.getInt(4));
				_weatherBean.setTemperature(rs.getInt(5));
				_weatherBean.setWind(rs.getString(6));
				_weatherBean.setForecast(rs.getString(7));

				list.add(_weatherBean);
			}
			return list;

		} catch (Exception e) {
			System.out.println(e);
		}
		return null;
	}

	public String generateReportID(String location, Date date) {

		try {
			con = DBUtil.getDBConnection();

			PreparedStatement ps = con.prepareStatement("SELECT WEATHER_SEQ.NEXTVAL FROM DUAL");

			ResultSet rs = ps.executeQuery();

			int seqNo = 0;
			if (rs.next()) {
				seqNo = rs.getInt(1);
			}

			String loc = location.substring(0, 2).toUpperCase();

			DateFormat format = new SimpleDateFormat("yyyyMMdd");
			String temp = format.format(date);

			String reportId = temp + loc + seqNo;

			return reportId;
		} catch (Exception e) {
			System.out.println(e);
			return null;
		}

	}

	public boolean reportExists(String location, Date date) {

		ArrayList<WeatherBean> list = new ArrayList<>();
		list = fetchForecast(location, date);

		if (list == null || list.isEmpty()) {
			return false;
		}
		return true;
	}

}
