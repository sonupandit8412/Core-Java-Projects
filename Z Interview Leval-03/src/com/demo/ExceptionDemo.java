package com.demo;

public class ExceptionDemo {

	public static int demo(){
		try {
			int a=10/0;
			return a;
		}
		catch(Exception e) {
			System.out.println("Cached exception");
			return 2;
		}
		finally {
			return 3;
		}
	}
	public static void main(String[] args) {
		
         System.out.println(demo());
	}

}
