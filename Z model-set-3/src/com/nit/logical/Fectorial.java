package com.nit.logical;

import java.util.Scanner;

public class Fectorial {

	public static void main(String[] args) {

      int fact=1;
      
      System.out.println("Enter fact value");
      Scanner sc=new Scanner(System.in);
      int n=sc.nextInt();
      
      for(int i=1; i<=n; i++) {
    	  fact=fact*i;
      }
      System.out.println("Factorial of ["+n+"] is -> "+fact);
	}
}
