package com.nit.inheritance;

public class Student extends Person {
     private static String institute;
     private int sno;
     private String course;
     private double fee;
     
     static 
     {
    	 System.out.println("Student class is loded");
     }
     
     public Student() {
    	 System.out.println("student details are loded");
     }
     
	public String getInstitute() {
		return institute;
	}
	public void setInstitute(String institute) {
		Student.institute = institute;
	}
	public int getSno() {
		return sno;
	}
	public void setSno(int sno) {
		this.sno = sno;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public double getFee() {
		return fee;
	}
	public void setFee(double fee) {
		this.fee = fee;
	}
	//some baseness logic reading to the students behebiour
	public void listen() {
		System.out.println(getName()+" is listening the :"+course+" course");
	}
	public void read() {
		
		
		System.out.println(getName()+" is reading the :"+course+" notes");
	}
	public void write() {
		System.out.println(getName()+" is wrating the :"+course+" course");
	}
	public void replay() {
		System.out.println(getName()+" is replay the :"+course+" course");
	}
	@Override
	public String toString() {
		return super.toString()+
				"\ninstitute: " + institute +
				"\nsno: " + sno +
				"\ncourse: " + course + 
				"\nfee: " + fee;
	}  
}
