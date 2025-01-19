package com.project;

import java.util.Scanner;

public class ProjectManager {

	public static void main(String[] args) {


		Scanner sc=new Scanner(System.in);
		Employee e=new Employee();
		Address a=new Address();
		
		System.out.println("Enter id");
		e.setId(sc.nextInt());
		
		sc.nextLine();
		System.out.println("Enter name");
		e.setName(sc.nextLine());
		
		System.out.println("Enter email");
		e.setEmailId(sc.nextLine());
		
		System.out.println("Enter number");
		e.setMobile(sc.nextLong());
		
		System.out.println("Enter Salary");
		e.setSalary(sc.nextDouble());
		sc.nextLine();
		System.out.println("Enter city");
		a.setCity(sc.nextLine());
		
		System.out.println("Enter PINCODe");
		a.setPincode(sc.nextLong());
		
		sc.nextLine();
		System.out.println("Enter contery");
		a.setCuntory(sc.nextLine());
		
		System.out.println("Enter state");
		a.setState(sc.nextLine());
		
		System.out.println("Id : "+e.getId());
		System.out.println("Name : "+e.getName());
		System.out.println("Email : "+e.getEmailId());
		System.out.println("Mobile : "+e.getMobile());
		
		System.out.println(a.getCity());
		System.out.println(a.getCuntory());
		System.out.println(a.getPincode());
	//	System.out.println(a.setState(null));
		
		System.out.println(e);
		
		

	}

}
