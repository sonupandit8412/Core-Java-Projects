package com.nit.sk.exception;
import java.io.*;
import java.util.*;
public class DivisionDemo {
	public static void div() {
		try {
			BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
			int a=-1;
			int b=-1;
		
		while(true) {
			try {
				System.out.println("Enter first number");
				a=Integer.parseInt(br.readLine());
				break;
		 }
			catch(NumberFormatException nfe){
				System.out.println("wrong input: enter only number");
			}
		}
		while(true) {
			try {
				System.out.println("Enter second number");
				b=Integer.parseInt(br.readLine());
				
				try {
					int c=a/b;
					System.out.println("Result:"+c);
				}
				catch(ArithmeticException ae) {
					System.out.println("Wrong input donot pass zero");
					continue;
				}
				break;
			}
			catch(NumberFormatException nfe) {
				System.out.println("wrong input:Enter only number");
			}
		}
	  }
		catch(IOException ioe) {
			ioe.printStackTrace();
		}
	}
	public static void main(String[]args) {
		DivisionDemo.div();
	}

}
