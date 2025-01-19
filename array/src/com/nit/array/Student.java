package com.nit.array;

import java.io.InputStream;

public class Student {
	private int sNo;
	private String sName;
	private String Course;
	private double fee;
	public Student(int sNo, String sName, String course, double fee) {
		super();
		this.sNo = sNo;
		this.sName = sName;
		Course = course;
		this.fee = fee;
	}
	public Student(InputStream in) {
		
	}
	public int getsNo() {
		return sNo;
	}
	public void setsNo(int sNo) {
		this.sNo = sNo;
	}
	public String getsName() {
		return sName;
	}
	public void setsName(String sName) {
		this.sName = sName;
	}
	public String getCourse() {
		return Course;
	}
	public void setCourse(String course) {
		Course = course;
	}
	public double getFee() {
		return fee;
	}
	public void setFee(double fee) {
		this.fee = fee;
	}
}
