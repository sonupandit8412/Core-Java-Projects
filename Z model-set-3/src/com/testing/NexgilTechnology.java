package com.testing;

import java.util.Scanner;

public class NexgilTechnology {

	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter day");
		int day=sc.nextInt();
		
		System.out.println("Enter month");
		int month=sc.nextInt();
		
		System.out.println("Enter years");
		int year=sc.nextInt();
		
		System.out.println(day+"/"+month+"/"+year);
		
		int y,m,d=0;
		y=2023-year;
		
		
		if(year%4==0 || year%400==0) {
			
			m=y*12+5-month;
		    d=m*30+1+5-day;
		
		System.out.println("("+(d%30-1)+"/"+(m%12-1)+"/"+y+" year)");
		}
		  
		else {
			
			m=y*12+5-month;
			d=m*30+5-day;
			
			System.out.println("("+d%30+"/"+(m%12)+"/"+y+" year)");
		}
	}
}
//23 1 22d
//22 1 22d


/*
 
 Emter Date
12
Enter Month
02
Enter yer
2005
Your age is 18 Years, 2 Month , 23 days

 
 
  if(month==04 || month==06 || month==9 || month==11) {
			
			d=30*m+5-day;
			m=12*y+5-month;

		}
		
		else if(month==02 ||month==04) {
			
			d=29*m+5-day;
			m=12*y+5-month;

		}
		
		else if(month==01 || month==03 || month==05 || month==07 || month==8 || month==10 || month==12) {
			d=31*m+5-day;
			m=12*y+5-month;

		}
		
		else {
			d=29*m+5-day;
			m=12*y+5-month;

		}
		System.out.println("("+y+"/"+m+"/"+d+")");
        System.out.println("("+y+"/"+m/144+"/"+d/m/m+")");
  
 
 */


