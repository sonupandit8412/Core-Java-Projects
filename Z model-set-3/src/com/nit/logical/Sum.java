package com.nit.logical;

import java.util.Scanner;

public class Sum {

	
	public static void main(String[] args) {
		
		int sum=0;
		
		System.out.println("Enter number");
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		
		for(int i=0; i<=n; i++) {
			sum+=i;
		}
        System.out.println("Sum : "+sum);

	}

}
