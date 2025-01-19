package com.nit.logical;

import java.util.Scanner;

public class LeapYear {

	public static void main(String[] args) {

        System.out.println("Enter the years");
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		
		if(n%4==0) {
	        System.out.println("leap year");
		}
		else if(n%100==0) {
	        System.out.println("not leap year");
		}
		else if(n%400==0) {
	        System.out.println("leap year");

		}
		else {
	        System.out.println("not leap year");

		}
	}

}
