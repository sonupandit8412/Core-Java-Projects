package com.nit.logical;

import java.util.Scanner;

public class FebonnaciSeries {

	public static void main(String[] args) {
		
		int first_no=0, second_no=1, result;
		int user_no;
		int count=0;
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		user_no=sc.nextInt();
		
		while(true) {
			result=first_no+second_no;
			count++;
			
			if(result>=user_no) {
				break;
			}
			
			first_no=second_no;
			second_no=result;
			
			System.out.println("\nFebbonaci number ["+count+"] is -> "+result);
		}
		
	}

}
