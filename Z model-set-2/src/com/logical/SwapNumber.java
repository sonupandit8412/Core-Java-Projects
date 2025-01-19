package com.logical;

import java.util.Scanner;

public class SwapNumber {

	public static void main(String[] args) {
 
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter n1");
		int x=sc.nextInt();
		
		System.out.println("Enter n2");
		int y=sc.nextInt();
		
		System.out.println(x+"  "+y);
		x=x+y;
		y=x-y;
		x=x-y;
		System.out.println(x+"  "+y);
	}
}
