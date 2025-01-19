package com.project;

public class Address {
	
	
	private String city;
	private long pincode;
	private String state;
	private String cuntory;
	
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public long getPincode() {
		return pincode;
	}
	public void setPincode(long pincode) {
		this.pincode = pincode;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public String getCuntory() {
		return cuntory;
	}
	public void setCuntory(String cuntory) {
		this.cuntory = cuntory;
	}
	@Override
	public String toString() {
		return  "Address [city=" + city + ", pincode=" + pincode + ", state=" + state + ", cuntory=" + cuntory + "]";
	}
	
}
