package com.wipro.weather.servlets;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.wipro.weather.bean.WeatherBean;
import com.wipro.weather.service.Administrator;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public String addForecast(HttpServletRequest request) {
    	String res = "";
    	WeatherBean wb = new WeatherBean();
    	wb.setLocation(request.getParameter("location"));
    	String dateStr = request.getParameter("date");
    	SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
    	try {
    		Date date = formatter.parse(dateStr);
    		wb.setDate(date);
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
    	wb.setHumidity(Integer.parseInt(request.getParameter("humidity")));
    	wb.setTemperature(Integer.parseInt(request.getParameter("temperature")));
    	wb.setWind(request.getParameter("wind"));
    	wb.setForecast(request.getParameter("forecast"));
    	try {
    		Administrator ad = new Administrator();
    		res = ad.addForecast(wb);
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
    	return res;
    }
    
    public WeatherBean viewForecast(HttpServletRequest request) {
    	Administrator ad = new Administrator();
    	String dateStr = request.getParameter("date");
    	SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
    	Date date = null;
    	try {
    		date = formatter.parse(dateStr);
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
    	return ad.viewForecast(request.getParameter("location"), date);
    }
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String action = request.getParameter("operation");
		if(action.equals("newForecast")) {
			if(addForecast(request).equals("FAIL")) {
				
				response.sendRedirect("error.html");
			}else {
				
				response.sendRedirect("success.html");
			}
		}
		if(action.equals("viewForecast")) {
			WeatherBean wb = viewForecast(request);
			if(wb == null){
				
				response.sendRedirect("displayForecast.jsp");
			}else {
				request.setAttribute("weather", wb);
				RequestDispatcher rd =
				        request.getRequestDispatcher("displayForecast.jsp");
				rd.forward(request, response);
			}
		}
	}

}
