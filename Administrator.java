package com.wipro.weather.service;

import java.util.Date;

import com.wipro.weather.bean.WeatherBean;
import com.wipro.weather.dao.WeatherDAO;
import com.wipro.weather.util.InvalidInputException;

public class Administrator {
	public String addForecast(WeatherBean weatherBean) throws InvalidInputException {
		if (weatherBean == null || weatherBean.getLocation() == null || weatherBean.getDate() == null) {
			throw new InvalidInputException();
		}
		if(weatherBean.getLocation().length() < 2 ) {
			return "INVALID LOCATION";
		}
		if(weatherBean.getDate().compareTo(new Date()) <= 0) {
			return "INVALID DATE";
		}
		WeatherDAO wd = new WeatherDAO();
		if(wd.reportExists(weatherBean.getLocation(), weatherBean.getDate())) {
			return "ALREADY EXISTS";
		}
		String id = wd.generateReportID(weatherBean.getLocation(), weatherBean.getDate());
		weatherBean.setReportId(id);
		return wd.createForecast(weatherBean);
	}
	
	public WeatherBean viewForecast(String location,Date date) {
		WeatherDAO wd = new WeatherDAO();
		return wd.fetchForecast(location, date);
	}
}
