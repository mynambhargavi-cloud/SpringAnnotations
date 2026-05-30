package com.spring.Springannotations;
import org.springframework.stereotype.Component;


@Component
public class Address {
	Address()
	{
		System.out.println("Address is created");
	}
   private String city;
   private int pincode;
public String getCity() {
	return city;
}
public void setCity(String city) {
	this.city = city;
}
public int getPincode() {
	return pincode;
}
public void setPincode(int pincode) {
	this.pincode = pincode;
}
   
}
