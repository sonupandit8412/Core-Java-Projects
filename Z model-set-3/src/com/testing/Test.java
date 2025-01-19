package com.testing;

import java.util.Scanner;

public class Test {

	public static void main(String[] args) {

		int i=1;
		int n=0;
		int sum=0;
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		
		int num=sc.nextInt();
		
		i=num;
		
		while(num>0) {
			n=num%10;
			num=num/10;
			sum=sum+(n*n*n);
		}
		if(sum==i) {
			System.out.println(i+" is an ARMSTRONG Number");
		}
		else {
			System.out.println(i+" is not an ARMSTRONG Number");
		}
	}
}
