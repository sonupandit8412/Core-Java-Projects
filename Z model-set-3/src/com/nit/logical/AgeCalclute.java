package com.nit.logical;

import java.time.LocalDate;
import java.time.Period;
import java.util.Date;
import java.util.Scanner;

public class AgeCalclute {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Emter Date");
		int d=sc.nextInt();
		
		System.out.println("Enter Month");
		int m=sc.nextInt();
		
		System.out.println("Enter yer");
		int y=sc.nextInt();
		
		
        LocalDate dob=LocalDate.of(y,m,d);
        
        //curent date of system
        LocalDate currDate=LocalDate.now();
        
        //diff betn two date
        Period period=Period.between(dob, currDate);
        
		System.out.println("Your age is "+period.getYears()+" Years, "+period.getMonths()+" Month , "+period.getDays()+" days");

		

	}

}
