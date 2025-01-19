package com.project;

public class Employee {
	
	private int id;
	private String name;
	private String emailId;
	private long mobile;
	private double salary;
	private Address address;
	
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmailId() {
		return emailId;
	}
	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}
	public long getMobile() {
		return mobile;
	}
	public void setMobile(long mobile) {
		this.mobile = mobile;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public Address getAddress() {
		return address;
	}
	public void setAddress(Address address) {
		this.address = address;
	}
	
	public  void go() {
		System.out.println(name+" is going Company");
	}
	
	public  void walk() {
		System.out.println(name+" is walking");
	}
	
	public  void Eate() {
		System.out.println(name+"  is Eateing");
	}
	
	public  void Work() {
		System.out.println(name+" is Working");
	}
	
	
	@Override
	public String toString() {
		return  "Employee [id=" + id + ", name=" + name + ", emailId=" + emailId + ", mobile=" + mobile + ", salary="
				+ salary + ", address=" + address + "]";
	}
	
	

}
