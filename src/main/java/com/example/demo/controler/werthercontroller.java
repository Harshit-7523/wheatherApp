package com.example.demo.controler;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Weather;
import com.example.demo.service.weatherservice;

@RestController
public class werthercontroller {
	
	
	@Autowired
	weatherservice service ;
	@PostMapping("weather")
	String addweatherDetail(@RequestBody Weather w) { 
		
		
		service.saveweatherdetails(w);
		return "weather add " ;
	}
	
	@GetMapping("weather/{ID}")

	Weather getweather(@PathVariable int ID) {
	return service.getweatherdetails(ID);
	
	}
}
