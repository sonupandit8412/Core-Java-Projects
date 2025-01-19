package com.logical;

import java.util.Scanner;

public class Febonacciseries {

	public static void main(String[] args) {
		
		int first_no=0;
		int second_no=1;
		int result;
		int user_no;
		int count=0;
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number");
		user_no=sc.nextInt();
		
		while(true) {
			result=first_no+second_no;
			count++;
			
			if(result>=user_no) {
				break;
			}
			first_no=second_no;
			second_no=result;
			System.out.println("\nfebbonacci no ["+count+"] is ->"+result);
		}
	}
}
