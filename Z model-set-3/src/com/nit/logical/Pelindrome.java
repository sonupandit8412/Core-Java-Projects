package com.nit.logical;

import java.util.Scanner;

public class Pelindrome {

	public static void main(String[] args) {

      String a,b;
      StringBuffer sb;
      
      System.out.println("Enter value");
      Scanner sc=new Scanner(System.in);
      a=sc.nextLine();
      
      sb=new StringBuffer(a);
      b=sb.reverse().toString();
      
      if(a.equals(b)) {
    	  System.out.println(a+" -> is pelondrome");
      }
      else {
		  System.out.println(a+" -> is not pelindrome");
	  }
	}
}
