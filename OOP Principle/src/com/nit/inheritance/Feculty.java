package com.nit.inheritance;

public class Feculty extends Person {
   private static String company;
   private int eno;
   private String department;
   private double salary;
public static String getCompany() {
	return company;
}
public static void setCompany(String company) {
	Feculty.company = company;
}
public int getEno() {
	return eno;
}
public void setEno(int eno) {
	this.eno = eno;
}
public String getDepartment() {
	return department;
}
public void setDepartment(String department) {
	this.department = department;
}
public double getSalary() {
	return salary;
}
public void setSalary(double salary) {
	this.salary = salary;
}
//faculty nature
public void Teach() {
	System.out.println(getName()+" is teaching:"+department+" course");
}
public void conducting() {
	System.out.println(getName()+" is codding:"+department+" Exam");
}
@Override
public String toString() {
	return super.toString()+
			"\ncompany: "+company+
			"\neno: " + eno + 
			"\ndepartment: " + department + 
			"\nsalary: " + salary;
}

}
