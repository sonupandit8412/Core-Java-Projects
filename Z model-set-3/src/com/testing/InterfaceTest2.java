package com.testing;

import java.util.Scanner;

public class InterfaceTest2
{
 
  public static void main(String[] args)
  {
	  Scanner sc=new Scanner(System.in);
	  
	  System.out.println("Enter value");
	  int n=sc.nextInt();
	  
	  System.out.println(Integer.toBinaryString(n));
	  System.out.println(Integer.toHexString(100));
	  System.out.println(Integer.toOctalString(5));
  }
}
