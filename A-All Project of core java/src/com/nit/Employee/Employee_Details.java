

package com.nit.Employee;

import java.time.*;
import java.time.LocalTime;
import java.util.Scanner;
//Employee.java
class EmployeeData {
	   public String eCompany,eName,eID,eDesg;
	   public EmployeeData(String cn,String a,String b,String c) {
		   this.eCompany=cn;
		   this.eName=a;
		   this.eID=b;
		   this.eDesg=c;
	   }
	   public void getEmployeeData() {
		   System.out.println("====Employee Data====");
		   System.out.println("Company Name : "+eCompany);
		   System.out.println("Name         : "+eName);
		   System.out.println("Emp-ID       : "+eID);
		   System.out.println("Dept Name    : "+eDesg);
		  
	   }
	}

//EmployeeActivity.java
class EmployeeActivity {
	   public String entry,exit;
	   public EmployeeActivity(String a,String b) {
		   
		   this.entry=a;
		   this.exit=b;
		   
	   }
	   public void getEmployeeActivity() {
		   System.out.println("====Employee Activity====");
		   System.out.println("Entery time  : "+entry+" AM");
		   System.out.println("Exit Time    : "+exit+"PM");
		   LocalDateTime date=LocalDateTime.now();
		   System.out.println("LocalDateTime:"+date);
	   }
	}


//Employeeaddrwss.java
class EmployeeAddress {
	public String StName,city;
	public int hNo,pinCode;
	public EmployeeAddress(int a,int b,String c,String d) {
		this.hNo=a;
		this.pinCode=b;
		this.StName=c;
		this.city=d;
	}
	public void getEmployeeAddress() {
		System.out.println("\n=====Employee Address=====");
		System.out.println("Hall NO      : "+hNo);
		System.out.println("Pin Code     : "+pinCode);
		System.out.println("State Name   : "+StName);
		System.out.println("City         : "+city);
	}
}

//EmployeeContact.java
class EmployeeContact {
	public String mId;
	public long mobNo;
	public EmployeeContact(String a,long b) {
		this.mId=a;
		this.mobNo=b;
	}
	public void getEmployeeContact() {
		 System.out.println("\n=====Employee Contact=====");
		 System.out.println("Email-id     : "+mId);
		 System.out.println("Mobile No.   : "+mobNo);
	}
}

//EmployeeSalary.java
class EmployeeSalary {
	public double bSal,totSal;
	
	public EmployeeSalary(double a,double b) {
		this.bSal=a;
		this.totSal=b;
	}
	public void getEmployeeSalary() {
		System.out.println("\n======Employee salary=======");
		 System.out.println("Basic salary : "+bSal);
		 
		 totSal=12*bSal;
		 System.out.println("Total Salary : "+totSal);
	}
}

//EmployeeDetails.java
public class Employee_Details {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the company Name");
		String eCompany=s.nextLine();
        System.out.println("Enter the Employee Name");
        String eName=s.nextLine();
        System.out.println("Enter the Employee emp-Id");
        String eID=s.nextLine();
        System.out.println("Enter the Employee DePartement");
        String eDesg=s.nextLine();
       EmployeeData ed=new EmployeeData(eCompany,eName,eID,eDesg);
       
       
       System.out.println("Enter the Enter time");
       String entry=s.nextLine();
       System.out.println("Enter the Exist time");
       String exist=s.nextLine();
       EmployeeActivity ea=new EmployeeActivity(entry,exist);
       
       
       System.out.println("Enter the hall No");
       int hNo=s.nextInt();
       System.out.println("Enter the pinCode");
       int pinCode=s.nextInt();
       s.nextLine();
       System.out.println("Enter the State Name ");
       String StName=s.nextLine();
       System.out.println("Enter the city");
       String city=s.nextLine();
       EmployeeAddress edd=new EmployeeAddress(hNo,pinCode,StName,city);
       
       System.out.println("Enter the Eail-id");
       String mId=s.nextLine();
       System.out.println("Enter the mob.No");
       long mobNO=s.nextLong();
       EmployeeContact ec=new EmployeeContact(mId,mobNO);
       
       System.out.println("Enter the basic Salary");
       double bSal=s.nextDouble();
      
       EmployeeSalary es=new EmployeeSalary(bSal, bSal);
       
       ed.getEmployeeData();
       ea.getEmployeeActivity();
       edd.getEmployeeAddress();
       ec.getEmployeeContact();
       es.getEmployeeSalary();

	}

}
