package com.nit.sk.exception;

public class Demo1 {
	
	void m1() {
		System.out.println("1");
		try {
			System.out.println("2");
			System.out.println(10/0);
			System.out.println("3");
		}
		catch(ArithmeticException ae) {
			System.out.println("4");
			try {
				System.out.println(10/0);
			}
			catch(ArithmeticException e) {
				System.out.println("5");
			}
			System.out.println("6");
		}
		System.out.println("7");
	}
	public static void main(String[] args) {
	       Demo1 d=new Demo1();
	       d.m1();
	}
}
