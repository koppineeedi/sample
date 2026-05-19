package com.example.demo.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class address {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;

private String address;
private Long pincode;
private Long mobilenumber;
private String doornumber;
private String landmark;
private String city;
private String state;
public Long getId() {
	return id;
}
public void setId(Long id) {
	this.id = id;
}
public String getAddress() {
	return address;
}
public void setAddress(String address) {
	this.address = address;
}
public Long getPincode() {
	return pincode;
}
public void setPincode(Long pincode) {
	this.pincode = pincode;
}
public Long getMobilenumber() {
	return mobilenumber;
}
public void setMobilenumber(Long mobilenumber) {
	this.mobilenumber = mobilenumber;
}
public String getDoornumber() {
	return doornumber;
}
public void setDoornumber(String doornumber) {
	this.doornumber = doornumber;
}
public String getLandmark() {
	return landmark;
}
public void setLandmark(String landmark) {
	this.landmark = landmark;
}
public String getCity() {
	return city;
}
public void setCity(String city) {
	this.city = city;
}
public String getState() {
	return state;
}
public void setState(String state) {
	this.state = state;
}
public address() {
	super();

}
public address(Long id, String address, Long pincode, Long mobilenumber, String doornumber, String landmark,
		String city, String state) {
	super();
	this.id = id;
	this.address = address;
	this.pincode = pincode;
	this.mobilenumber = mobilenumber;
	this.doornumber = doornumber;
	this.landmark = landmark;
	this.city = city;
	this.state = state;
}

}
