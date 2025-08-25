package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Weather {
	
	@Id
 private int cityID ;
 private String cityname;
 private int temp ;
 public int getCityID() {
	return cityID;
 }
 public void setCityID(int cityID) {
	this.cityID = cityID;
 }
 public String getCityname() {
	return cityname;
 }
 public void setCityname(String cityname) {
	this.cityname = cityname;
 }
 public int getTemp() {
	return temp;
 }
 public void setTemp(int temp) {
	this.temp = temp;
 }	
	
	
}
