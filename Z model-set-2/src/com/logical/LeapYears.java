package com.logical;

import java.util.Scanner;

public class LeapYears {

	public static void main(String[] args) {
 
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter years");
		
		int n=sc.nextInt();
		if(n%4==0) {
			System.out.println(n+" is Leap Years");
		}
		else if(n%100==0) {
			System.out.println(n+" is Not leap years");
		}
		else if(n%400==0) {
			System.out.println(n+" is leap years");
		}
		else
			System.out.println("Not leap years");
	}
}
