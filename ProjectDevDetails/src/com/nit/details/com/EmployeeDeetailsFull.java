package com.nit.details.com;
import java.util.Scanner;
import p1.*;
public class EmployeeDeetailsFull {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
        System.out.println("Enter the email");
        String eId=s.nextLine();
        System.out.println("Enter the e name");
        String eName=s.nextLine();
        System.out.println("Enter the eDesg");
        String eDesg=s.nextLine();
       EmployeeData ed=new EmployeeData(eId,eName,eDesg);
       
       System.out.println("Enter the hNo");
       int hNo=s.nextInt();
       System.out.println("Enter the pinCode");
       int pinCode=s.nextInt();
       s.nextLine();
       System.out.println("Enter the StName ");
       String StName=s.nextLine();
       System.out.println("Enter the city");
       String city=s.nextLine();
       EmployeeAddress edd=new EmployeeAddress(hNo,pinCode,StName,city);
       
       System.out.println("Enter the Mid");
       String mId=s.nextLine();
       System.out.println("Enter the mobNo");
       long mobNO=s.nextLong();
       EmployeeContact ec=new EmployeeContact(mId,mobNO);
       
       System.out.println("Enter the bSal");
       double bSal=s.nextDouble();
       System.out.println("Enter the totSal");
       double totSal=s.nextDouble();
       EmployeeSalary es=new EmployeeSalary(bSal,totSal);
       
       
       ed.getEmployeeData();
       edd.getEmployeeAddress();
       ec.getEmployeeContact();
       es.getEmployeeSalary();
	}

}
