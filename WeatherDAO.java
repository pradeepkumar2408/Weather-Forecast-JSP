package com.wipro.weather.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.wipro.weather.bean.WeatherBean;
import com.wipro.weather.util.DBUtil;

public class WeatherDAO {
	
	public String createForecast(WeatherBean weatherBean) {
		int res = 0;
		try {
		Connection con = DBUtil.getDBConnection();
		PreparedStatement pst = con.prepareStatement("INSERT INTO WEATHER_TB VALUES(?,?,?,?,?,?,?)");
		pst.setString(1, weatherBean.getReportId());
		pst.setString(2, weatherBean.getLocation());
		pst.setDate(3, new java.sql.Date(weatherBean.getDate().getTime()));
		pst.setInt(4,weatherBean.getHumidity());
		pst.setInt(5, weatherBean.getTemperature());
		pst.setString(6, weatherBean.getWind());
		pst.setString(7, weatherBean.getForecast());
		res = pst.executeUpdate();
		}catch(Exception e) {
			e.printStackTrace();
		}
		if(res > 0)
			return weatherBean.getReportId();
		return "FAIL";
	}
	
	public WeatherBean fetchForecast(String location, Date date) {
		WeatherBean wb = null;
		try {
			Connection con = DBUtil.getDBConnection();
			PreparedStatement pst = con.prepareStatement("SELECT * FROM WEATHER_TB WHERE LOCATION = ? AND R_DATE = ?");
			pst.setString(1, location);
			pst.setDate(2, new java.sql.Date(date.getTime()));
			ResultSet rs = pst.executeQuery();
			if(rs.next()) {
				wb = new WeatherBean();
				wb.setReportId(rs.getString(1));
				wb.setLocation(rs.getString(2));
				wb.setDate(rs.getDate(3));
				wb.setHumidity(rs.getInt(4));
				wb.setTemperature(rs.getInt(5));
				wb.setWind(rs.getString(6));
				wb.setForecast(rs.getString(7));
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return wb;
	}
	
	public String generateReportID(String location, Date date) {
		String res = "",sequence="";
		try {
			Connection con = DBUtil.getDBConnection();
			PreparedStatement pst = con.prepareStatement("SELECT WEATHER_SEQ.NEXTVAL FROM DUAL");
			ResultSet rs = pst.executeQuery();
			if(rs.next()) {
				sequence = String.valueOf(rs.getInt(1));
			}
			DateFormat format = new SimpleDateFormat("yyyy-MM-dd");
			String temp = format.format(date);
			res += (temp+location.substring(0, 2).toUpperCase()+sequence);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return res;
	}
	
	public boolean reportExists(String location,Date date) {
		WeatherBean wb = fetchForecast(location, date);
		return wb == null ? false : true;
	}
}
